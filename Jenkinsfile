pipeline {
  agent any

  environment {
    JAVA_VERSION   = '17'
    MAVEN_VERSION  = '3.9.9'
    MAVEN_OPTS     = '-Dmaven.repo.local=.m2/repository'
  }

  options {
    timestamps()
    timeout(time: 60, unit: 'MINUTES')
  }

  stages {
    stage('Environment Setup') {
      steps {
        script {
          echo '🔍 Preparing Java & Maven for Docker-friendly environments...'

          // Figure out SUDO prefix (empty inside most containers)
          def SUDO = sh(script: 'command -v sudo >/dev/null 2>&1 && echo sudo || echo ""', returnStdout: true).trim()
          echo "SUDO helper: '${SUDO ?: "(none)"}'"

          // Detect package manager
          def PKG = sh(script: '''
            if command -v apt-get >/dev/null 2>&1; then echo apt;
            elif command -v dnf >/dev/null 2>&1; then echo dnf;
            elif command -v yum >/dev/null 2>&1; then echo yum;
            elif command -v apk >/dev/null 2>&1; then echo apk;
            else echo none; fi
          ''', returnStdout: true).trim()
          echo "Package manager: ${PKG}"

          // Small helper to run package commands with/without sudo
          def pkg = { String cmd ->
            if (SUDO) { sh "${SUDO} ${cmd}" } else { sh cmd }
          }

          // Ensure curl exists (needed for Maven tarball fallback)
          if (sh(script: 'command -v curl >/dev/null 2>&1 && echo ok || echo no', returnStdout: true).trim() != 'ok') {
            if (PKG != 'none') {
              echo '📦 Installing curl...'
              if (PKG == 'apt') { pkg('apt-get update -y'); pkg('apt-get install -y curl') }
              if (PKG == 'dnf') { pkg('dnf install -y curl') }
              if (PKG == 'yum') { pkg('yum install -y curl') }
              if (PKG == 'apk') { pkg('apk add --no-cache curl') }
            } else {
              error('curl is required but no package manager is available.')
            }
          }

          // -------- Java check / install ----------
          def javaOK = false
          try {
            def line = sh(script: 'java -version 2>&1 | head -n1', returnStdout: true).trim()
            echo "✅ Found Java: ${line}"
            def m = (line =~ /version "(\\d+)(?:[\\.\\-_].*)?"/)
            if (m) {
              def cur = (m[0][1] as int)
              if (cur >= (env.JAVA_VERSION as int)) {
                javaOK = true
                echo "✅ Java ${cur} meets requirement ${env.JAVA_VERSION}"
              } else {
                echo "⚠️ Java ${cur} < required ${env.JAVA_VERSION}"
              }
            }
          } catch (ignored) { echo '❌ Java not found.' }

          if (!javaOK) {
            echo "📦 Installing OpenJDK ${env.JAVA_VERSION}..."
            if (PKG == 'apt') {
              pkg('apt-get update -y')
              pkg("apt-get install -y openjdk-${env.JAVA_VERSION}-jdk")
            } else if (PKG == 'dnf') {
              pkg("dnf install -y java-${env.JAVA_VERSION}-openjdk java-${env.JAVA_VERSION}-openjdk-devel")
            } else if (PKG == 'yum') {
              pkg("yum install -y java-${env.JAVA_VERSION}-openjdk java-${env.JAVA_VERSION}-openjdk-devel")
            } else if (PKG == 'apk') {
              // Alpine uses package names like openjdk17
              pkg("apk add --no-cache openjdk${env.JAVA_VERSION}-jre openjdk${env.JAVA_VERSION}-jdk")
            } else {
              error("No supported package manager to install Java ${env.JAVA_VERSION}.")
            }
            sh 'java -version 2>&1 | head -n1'
          }

          // -------- Maven check / install ----------
          def mvnOK = false
          try {
            def mvnLine = sh(script: 'mvn -v | head -n1', returnStdout: true).trim()
            echo "✅ Found Maven: ${mvnLine}"
            mvnOK = true
          } catch (ignored) { echo 'ℹ️ Maven not found.' }

          if (!mvnOK) {
            def pkgInstalled = false
            if (PKG != 'none') {
              echo "📦 Trying to install Maven via ${PKG}..."
              try {
                if (PKG == 'apt') { pkg('apt-get update -y'); pkg('apt-get install -y maven') }
                if (PKG == 'dnf') { pkg('dnf install -y maven') }
                if (PKG == 'yum') { pkg('yum install -y maven') }
                if (PKG == 'apk') { pkg('apk add --no-cache maven') }
                sh 'mvn -v | head -n1'
                pkgInstalled = true
                echo '✅ Maven installed via package manager.'
              } catch (ignored) {
                echo '⚠️ Package manager Maven install failed; using tarball fallback.'
              }
            }

            if (!pkgInstalled) {
              // Download Apache Maven tarball into workspace and export PATH
              sh """
                set -eux
                MAVEN_VER="${MAVEN_VERSION}"
                BASE_URL="https://archive.apache.org/dist/maven/maven-3/\$MAVEN_VER/binaries"
                TARBALL="apache-maven-\$MAVEN_VER-bin.tar.gz"
                mkdir -p .maven
                cd .maven
                if [ ! -f "\$TARBALL" ]; then
                  curl -fSL "\$BASE_URL/\$TARBALL" -o "\$TARBALL"
                fi
                tar -xzf "\$TARBALL"
              """
              env.M2_HOME = "${env.WORKSPACE}/.maven/apache-maven-${env.MAVEN_VERSION}"
              env.PATH = "${env.M2_HOME}/bin:${env.PATH}"
              sh 'mvn -v | head -n1'
              echo '✅ Maven installed via tarball; PATH updated for this build.'
            }
          }

          // Final sanity
          sh '''
            echo "—— Tool Versions ——"
            java -version 2>&1 | head -n1 || true
            mvn -v | head -n2 || true
          '''
        }
      }
    }

    stage('Checkout') {
      steps {
        git branch: 'main',
            url: 'https://github.com/ck-xmedia/oracle-forms.git'
      }
    }

    stage('Install Dependencies') {
      steps {
        timeout(time: 10, unit: 'MINUTES') {
          sh 'mvn -B dependency:go-offline'
        }
      }
    }

    stage('Build') {
      steps {
        timeout(time: 15, unit: 'MINUTES') {
          sh 'mvn -B clean compile'
        }
      }
    }

    stage('Test') {
      steps {
        timeout(time: 20, unit: 'MINUTES') {
          sh 'mvn -B test'
        }
      }
      post {
        always {
          junit '**/target/surefire-reports/*.xml'
        }
      }
    }

    stage('Package') {
      steps {
        timeout(time: 10, unit: 'MINUTES') {
          sh 'mvn -B package -DskipTests'
        }
      }
    }
  }

  post {
    always {
      cleanWs()
    }
    success {
      emailext (
        subject: "Build Successful: ${currentBuild.fullDisplayName}",
        body: "Build completed successfully: ${env.BUILD_URL}",
        recipientProviders: [[$class: 'DevelopersRecipientProvider']]
      )
    }
    failure {
      emailext (
        subject: "Build Failed: ${currentBuild.fullDisplayName}",
        body: "Build failed. Check console output at: ${env.BUILD_URL}",
        recipientProviders: [[$class: 'DevelopersRecipientProvider']]
      )
    }
  }
}
