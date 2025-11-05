pipeline {
    agent any

    tools {
        // Assuming Maven is configured in Jenkins Global Tool Configuration
        maven 'Maven 3.8.1' 
        // Assuming Java is configured in Jenkins Global Tool Configuration
        jdk 'Java 1.8'
    }

    stages {
        stage('Checkout') {
            steps {
                git 'https://github.com/your-repo/your-project.git' // Replace with your repository URL
            }
        }
        stage('Build') {
            steps {
                sh 'mvn clean install -DskipTests'
            }
        }
        stage('Test') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                    // Allure Report generation
                    // allure([includeProperties: false, jdk: '', results: [[path: 'allure-results']]])
                }
            }
        }
        stage('Allure Report') {
            steps {
                script {
                    // This step assumes you have the Allure Commandline installed and configured in Jenkins
                    // Or, you can use the Allure Maven plugin to generate the report
                    // sh 'allure generate --clean allure-results -o allure-report'
                    // allure([includeProperties: false, jdk: '', results: [[path: 'allure-results']]])
                }
            }
        }
    }
}