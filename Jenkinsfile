pipeline {
    agent any

    environment {
        BASE_URL = 'https://portfolio-two-taupe-32hpsrfh8d.vercel.app/'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Install Node Dependencies') {
            steps {
                sh 'npm install'
            }
        }

        stage('Run Selenium Tests (Maven)') {
            steps {
                sh '''
                    MVN_BIN=$(command -v mvn || echo "/Applications/IntelliJ IDEA.app/Contents/plugins/maven/lib/maven3/bin/mvn")
                    "$MVN_BIN" test -DbaseUrl=${BASE_URL}
                '''
            }
        }

        stage('Run Cypress E2E Test') {
            steps {
                sh 'npm run cy:run'
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: '**/target/surefire-reports/*.xml'
        }
    }
}
