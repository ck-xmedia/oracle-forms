pipeline {
  agent any

  environment {
    JAVA_VERSION   = '17'
    MAVEN_VERSION  = '3.9.9'
    MAVEN_OPTS     = '-Dmaven.repo.local=.m2/repository'
    // M2_HOME and PATH will be set dynamically after install if needed
  }

  options {
    timestamps()
    timeout(time: 60, unit: 'MINUTES')
  }

  stages {
    stage('Environment Setup') {
      steps {
        script {
          echo '🔍 Checking Java & Maven environment...'

          // Helper to run root or sudo based on availability
          def runPkg = { cmd ->
            def haveSudo = sh(script: 'command -v sudo >/dev/null 2>&1 && echo yes || echo no', returnStdout: true).trim() == 'yes'
            if (haveSudo) {
              sh "sudo ${cmd}"
            } else {
              sh cmd
            }
          }

          // Detect package manager
          def pkgMgr = sh(script: '''
            if command -v apt-get >/dev/null 2>&1; then echo apt;
            elif command -v dnf >/dev/null 2>&1; then echo dnf;
            elif command -v yum >/dev/null 2>&1; then echo yum;
            elif command -v apk >/dev/null 2>&1; then echo apk;
            else echo none; fi
          ''', returnStdout: true).trim()

          // Ensure basic tools
          try {
            sh 'command -v curl >/dev/null 2>&1 || true'
          } catch (ignored) {}
          if (sh(script: 'command -v curl >/dev/null 2>&1 && echo ok || echo no', returnStdout: true).trim() != 'ok') {
            if (pkgMgr != 'none') {
              echo '📦 Installing curl...'
              if (pkgMgr == 'apt') { runPkg('apt-get update -y'); runPkg('apt-get install -y curl'); }
              else if (pkgMgr == 'dnf') { runPkg('dnf install -y curl'); }
              else if (pkgMgr == 'yum') { runPkg('yum install -y curl'); }
              else if (pkgMgr == 'apk') { runPkg('apk add --no-cache curl'); }
            }
          }

          // --- Java check/install ---
          def javaOk = false
          try {
            def out = sh(script: 'java -version 2>&1 | head -n1', returnStdout: true).trim()
            echo "✅ Found Java: ${out}"
            def m = (out =~ /version "(\\d+)(?:[\\.\\-_].*)?"/)
            if (m) {
              def ver = m[0][1] as int
              if (ver >= (env.JAVA_VERSION as int)) {
                javaOk = true
                echo "✅ Java version ${ver} meets requirement ${env.JAVA_VERSION}"
              } else {
                echo "⚠️ Java version ${ver} < required ${env.JAVA_VERSION}"
              }
            }
          } catch (e) {
            echo "❌ Java not found: ${e.getMessage()}"
          }

          if (!javaOk) {
            echo "📦 Installing OpenJDK ${env.JAVA_VERSION}..."
            if (pkgMgr == 'apt') {
              runPkg('apt-get update -y')
              runPkg("apt-get install -y openjdk-${env.JAVA_VERSION}-jdk")
            } else if (pkgMgr == 'dnf') {
              runPkg("dnf install -y java-${env.JAVA_VERSION}-openjdk java-${env.JAVA_VERSION}-openjdk-devel")
            } else if (pkgMgr == 'yum') {
              runPkg("yum install -y java-${env.JAVA_VERSION}-openjdk java-${env.JAVA_VERSION}-openjdk-devel")
            } else if (pkgMgr == 'apk') {
              runPkg("apk add --no-cache openjdk${env.JAVA_VERSION}-jre openjdk${env.JAVA_VERSION}-jdk")
            } else {
              error("No supported package manager found to install Java. Please provide Java ${env.JAVA_VERSION}.")
            }
            sh 'java -version 2>&1 | head -n1'
          }

          // --- Maven check/install ---
          def mavenOk = false
          try {
            def mvnOut = sh(script: 'mvn -v | head -n1', returnStdout: true).trim()
            echo "✅ Found Maven: ${mvnOut}"
            mavenOk = true
          } catch (e) {
            echo "ℹ️ Maven not found; will install."
          }

          if (!mavenOk) {
            def installedViaPkg = false
            if (pkgMgr != 'none') {
              echo "📦 Trying to install Maven via ${pkgMgr}..."
              try {
                if (pkgMgr == 'apt') {
                  runPkg('apt-get update -y')
                  runPkg('apt-get install -y maven')
                } else if (pkgMgr == 'dnf') {
                  runPkg('dnf install -y maven')
                } else if (pkgMgr == 'yum') {
                  runPkg('yum install -y maven')
                } else if (pkgMgr == 'apk') {
                  runPkg('apk add --no-cache maven')
                }
                sh 'mvn -v | head -n1'
                installedViaPkg = true
                echo '✅ Maven installed via package manager.'
              } catch (ignored) {
                echo "⚠️ Package manager Maven install failed; falling back to binary tarball."
              }
            }

            if (!installedViaPkg) {
              // Fallback: download Maven to workspace and export PATH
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
              // Wire up PATH for the rest of this build
              env.M2_HOME = "${env.WORKSPACE}/.maven/apache-maven-${env.MAVEN_VERSION}"
              env.PATH = "${env.M2_HOME}/bin:${env.PATH}"
              sh 'mvn -v | head -n1'
              echo '✅ Maven installed from tarball and PATH updated.'
            }
          }

          // Show final tool versions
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
