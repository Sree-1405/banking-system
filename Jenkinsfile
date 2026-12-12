pipeline {
    agent any

    stages {
        stage('Build and Test') {
            steps {
                bat 'mvnw.cmd -B clean verify'
            }
        }

        stage('Deploy') {
    steps {
        withCredentials([string(credentialsId: 'mysql-db-password', variable: 'SPRING_DATASOURCE_PASSWORD')]) {
            bat '''
                docker rm -f banking-system-app 2>NUL
                docker run -d --name banking-system-app --restart unless-stopped -p 8081:8080 -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/banking_db -e SPRING_DATASOURCE_USERNAME=root -e SPRING_DATASOURCE_PASSWORD banking-system:latest
            '''
        }
    }
}
}
