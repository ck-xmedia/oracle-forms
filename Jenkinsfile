pipeline {
    agent any
    
    environment {
        JAVA_VERSION = '17'
        MAVEN_HOME = '/usr/share/maven'
        MAVEN_OPTS = '-Dmaven.repo.local=.m2/repository'
    }
    
    options {
        timestamps()
        timeout(time: 60, unit: 'MINUTES')
    }
    
    stages {
        stage('Environment Setup') {
            steps {
                script {
                    echo '🔍 Checking Java environment...'
                    
                    def javaInstalled = false
                    def javaVersionCorrect = false
                    
                    try {
                        def javaVersion = sh(
                            script: 'java -version 2>&1',
                            returnStdout: true
                        ).trim()
                        
                        echo "✅ Found Java: ${javaVersion}"
                        javaInstalled = true
                        
                        def versionMatch = javaVersion =~ /version "(\d+).*"/
                        if (versionMatch) {
                            def currentVersion = versionMatch[0][1]
                            def requiredVersion = JAVA_VERSION
                            
                            if (currentVersion.toInteger() >= requiredVersion.toInteger()) {
                                javaVersionCorrect = true
                                echo "✅ Java version ${currentVersion} meets requirement of ${requiredVersion}"
                            } else {
                                echo "⚠️ Java version ${currentVersion} below required ${requiredVersion}"
                            }
                        }
                    } catch (Exception e) {
                        echo "❌ Java not found: ${e.message}"
                    }
                    
                    if (!javaInstalled || !javaVersionCorrect) {
                        echo "📦 Installing Java ${JAVA_VERSION}..."
                        try {
                            sh 'sudo apt-get update'
                            sh "sudo apt-get install -y openjdk-${JAVA_VERSION}-jdk"
                            
                            def verifyVersion = sh(
                                script: 'java -version 2>&1',
                                returnStdout: true
                            ).trim()
                            echo "✅ Installed Java: ${verifyVersion}"
                        } catch (Exception e) {
                            error("Failed to install Java ${JAVA_VERSION}: ${e.message}")
                        }
                    }
                    
                    // Install Maven if not present
                    try {
                        def mavenVersion = sh(
                            script: 'mvn --version',
                            returnStdout: true
                        ).trim()
                        echo "✅ Found Maven: ${mavenVersion}"
                    } catch (Exception e) {
                        echo "📦 Installing Maven..."
                        sh 'sudo apt-get update'
                        sh 'sudo apt-get install -y maven'
                    }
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
                    sh 'mvn dependency:go-offline'
                }
            }
        }
        
        stage('Build') {
            steps {
                timeout(time: 15, unit: 'MINUTES') {
                    sh 'mvn clean compile'
                }
            }
        }
        
        stage('Test') {
            steps {
                timeout(time: 20, unit: 'MINUTES') {
                    sh 'mvn test'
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
                    sh 'mvn package -DskipTests'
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