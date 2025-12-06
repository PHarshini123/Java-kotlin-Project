pipeline {
    agent any

    environment {
        // Adjust these if needed for your Jenkins agent
        JAVA_HOME = "/usr/lib/jvm/java-17-openjdk"
        PATH = "${JAVA_HOME}/bin:${env.PATH}"
    }

    tools {
        jdk 'java-17'        // Name of JDK configured in Jenkins
        maven 'Maven3'       // Name of Maven configured in Jenkins
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code...'
                checkout scm
            }
        }

        stage('Clean') {
            steps {
                echo 'Cleaning previous builds...'
                sh 'mvn clean'
            }
        }

        stage('Compile') {
            steps {
                echo 'Compiling Kotlin and Java sources...'
                sh 'mvn compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running unit tests...'
                sh 'mvn test'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                echo 'Packaging Spring Boot application...'
                sh 'mvn package'
            }
        }

        stage('Archive') {
            steps {
                echo 'Archiving built artifact...'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
    }

    post {
        success {
            echo 'Build, test, and package completed successfully!'
        }
        failure {
            echo 'Build failed. Check the console output for details.'
        }
    }
}
