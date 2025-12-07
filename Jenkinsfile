pipeline {
    agent any

    tools {
        jdk 'java-17'        // Jenkins JDK tool name
        maven 'Maven3'       // Jenkins Maven tool name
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
                bat 'mvn clean'
            }
        }

        stage('Compile') {
            steps {
                echo 'Compiling Kotlin and Java sources...'
                bat 'mvn compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running unit tests...'
                bat 'mvn test'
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
                bat 'mvn package'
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
