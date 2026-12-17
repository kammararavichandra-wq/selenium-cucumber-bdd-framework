// Jenkins declarative pipeline
// Needs: Maven and JDK 17 set up in Manage Jenkins > Tools (names below),
// plus the JUnit and HTML Publisher plugins.
pipeline {
    agent any

    tools {
        maven 'Maven'
        jdk 'JDK17'
    }

    parameters {
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser to run on')
        string(name: 'TAGS', defaultValue: '@smoke or @regression', description: 'Cucumber tags, e.g. @smoke')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run browser in headless mode')
    }

    triggers {
        // Nightly regression on weekdays
        cron('H 2 * * 1-5')
    }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '20'))
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Run Tests') {
            steps {
                script {
                    def cmd = "mvn clean test -Dbrowser=${params.BROWSER} -Dheadless=${params.HEADLESS} \"-Dcucumber.filter.tags=${params.TAGS}\""
                    if (isUnix()) {
                        sh cmd
                    } else {
                        bat cmd
                    }
                }
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
            publishHTML(target: [
                reportName           : 'Cucumber Report',
                reportDir            : 'target/cucumber-reports',
                reportFiles          : 'cucumber.html',
                keepAll              : true,
                alwaysLinkToLastBuild: true,
                allowMissing         : true
            ])
            archiveArtifacts artifacts: 'target/cucumber-reports/**, target/screenshots/**', allowEmptyArchive: true
        }
    }
}
