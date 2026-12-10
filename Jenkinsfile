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
                    if command -v mvn >/dev/null 2>&1; then
                        MVN_BIN=$(command -v mvn)
                    else
                        if [ ! -x /tmp/apache-maven-3.9.9/bin/mvn ]; then
                            curl -sL https://archive.apache.org/dist/maven/maven-3/3.9.9/binaries/apache-maven-3.9.9-bin.tar.gz | tar -xz -C /tmp
                        fi
                        MVN_BIN=/tmp/apache-maven-3.9.9/bin/mvn
                    fi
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
