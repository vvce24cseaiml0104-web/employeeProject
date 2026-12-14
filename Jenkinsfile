
pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven'
    }

    stages {

        stage('Git Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/vvce24cseaiml0104-web/employeeProject.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                bat 'mvn package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                bat '"C:\\Users\\Madhu Priya\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" build -t employee-project .'
            }
        }
    }

    post {
        success {
            echo 'Employee Project Build Successful!'
        }

        failure {
            echo 'Employee Project Build Failed!'
        }
    }
}
