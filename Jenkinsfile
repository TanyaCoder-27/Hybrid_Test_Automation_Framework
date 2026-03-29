pipeline {
    agent any
    
    parameters {
        choice(
            name: 'BROWSER',
            choices: ['chrome', 'edge', 'firefox'],
            description: 'Select browser for UI tests'
        )
        choice(
            name: 'ENVIRONMENT',
            choices: ['dev', 'staging', 'prod'],
            description: 'Select environment'
        )
    }
    
    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        
        stage('Setup') {
            steps {
                script {
                    // Update browser configuration
                    sh "sed -i 's/browser.type=.*/browser.type=${params.BROWSER}/' common/src/main/resources/config.properties"
                    
                    // Clean and install dependencies
                    sh 'mvn clean install -DskipTests'
                }
            }
        }
        
        stage('Run API Tests') {
            steps {
                dir('api-tests') {
                    sh 'mvn test'
                }
                publishHTML([
                    allowMissing: false,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'api-tests/target/allure-results',
                    reportFiles: 'index.html',
                    reportName: 'API Test Report'
                ])
            }
        }
        
        stage('Run UI Tests') {
            steps {
                dir('ui-tests') {
                    sh 'mvn test'
                }
                publishHTML([
                    allowMissing: false,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'ui-tests/target/extent-reports',
                    reportFiles: 'ExtentReport.html',
                    reportName: 'UI Test Report'
                ])
            }
        }
        
        stage('Generate Combined Report') {
            steps {
                script {
                    // Create combined test summary
                    sh '''
                    echo "=== HYBRID FRAMEWORK TEST EXECUTION SUMMARY ===" > test-summary.txt
                    echo "Browser: ${BROWSER}" >> test-summary.txt
                    echo "Environment: ${ENVIRONMENT}" >> test-summary.txt
                    echo "Timestamp: $(date)" >> test-summary.txt
                    echo "" >> test-summary.txt
                    echo "API Tests Results:" >> test-summary.txt
                    cat api-tests/target/surefire-reports/TEST-*.xml | grep -o 'tests="[0-9]*" failures="[0-9]*"' >> test-summary.txt || echo "No API test results found" >> test-summary.txt
                    echo "" >> test-summary.txt
                    echo "UI Tests Results:" >> test-summary.txt
                    cat ui-tests/target/surefire-reports/TEST-*.xml | grep -o 'tests="[0-9]*" failures="[0-9]*"' >> test-summary.txt || echo "No UI test results found" >> test-summary.txt
                    '''
                    
                    archiveArtifacts artifacts: 'test-summary.txt', allowEmptyArchive: true
                    archiveArtifacts artifacts: '**/screenshots/*.png', allowEmptyArchive: true
                }
            }
        }
    }
    
    post {
        always {
            // Archive all test results
            archiveArtifacts artifacts: '**/target/*.html', allowEmptyArchive: true
            archiveArtifacts artifacts: '**/target/allure-results/**/*', allowEmptyArchive: true
            archiveArtifacts artifacts: '**/screenshots/**/*', allowEmptyArchive: true
            
            // Publish test results
            publishTestResults testResultsPattern: '**/target/surefire-reports/TEST-*.xml'
            
            // Clean workspace
            cleanWs()
        }
        
        success {
            echo '✅ Hybrid Framework Tests Completed Successfully!'
            mail to: 'team@example.com',
                 subject: "✅ Hybrid Framework Test Success - ${env.BUILD_NUMBER}",
                 body: "All tests passed successfully for browser: ${params.BROWSER}"
        }
        
        failure {
            echo '❌ Hybrid Framework Tests Failed!'
            mail to: 'team@example.com',
                 subject: "❌ Hybrid Framework Test Failure - ${env.BUILD_NUMBER}",
                 body: "Tests failed for browser: ${params.BROWSER}. Please check the build logs."
        }
    }
}
