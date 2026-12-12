pipeline {
    agent any

    stages {
        stage('Build and Test') {
            steps {
                bat 'mvnw.cmd -B clean verify'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat 'docker build -t banking-system:%BUILD_NUMBER% -t banking-system:latest .'
            }
        }
    }
}
