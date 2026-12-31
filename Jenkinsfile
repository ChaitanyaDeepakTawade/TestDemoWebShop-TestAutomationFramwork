// Demo Web Shop - Playwright Java tests
// Runs on a Windows Jenkins. The code comes from Git ("Pipeline script from SCM").

pipeline {

    // Jenkins agent started from your own Windows login.
    // Edge does not start under the Local System account of the Jenkins service.
    agent { label 'windows-user' }

    tools {
        // Name from Manage Jenkins > Tools > Maven installations
        maven 'Maven-3.9.11'
    }

    parameters {
        choice(name: 'BROWSER', choices: ['all', 'chrome', 'edge'], description: 'Browser to run the tests in')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run without a visible browser window')
    }

    triggers {
        // Every night at 00:05
        cron('5 0 * * *')
    }

    options {
        timestamps()
        disableConcurrentBuilds()
        timeout(time: 60, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {

        stage('Build') {
            steps {
                // Old reports must not be mixed with the reports of this build
                bat 'if exist reports rmdir /s /q reports'
                bat 'mvn -B clean test-compile'
            }
        }

        stage('Chrome Tests') {
            when { expression { params.BROWSER != 'edge' } }
            steps {
                // Failed tests make the build yellow (unstable), so the next stages still run
                bat "mvn -B clean test -DsuiteFile=testng-chrome.xml -Dheadless=${params.HEADLESS} -Dmaven.test.failure.ignore=true"
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'target/surefire-reports/TEST-*.xml'
                }
            }
        }

        stage('Edge Tests') {
            when { expression { params.BROWSER != 'chrome' } }
            steps {
                bat "mvn -B clean test -DsuiteFile=testng-edge.xml -Dheadless=${params.HEADLESS} -Dmaven.test.failure.ignore=true"
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'target/surefire-reports/TEST-*.xml'
                }
            }
        }
    }

    post {
        always {
            // Traces are about 200 MB per run, so they stay in the workspace until the next build
            archiveArtifacts artifacts: 'reports/**', excludes: 'reports/**/Traces/**', allowEmptyArchive: true

            publishHTML(target: [
                reportName           : 'Extent Report',
                reportDir            : 'reports',
                reportFiles          : '**/ExtentReport.html',
                includes             : '**/*.html,**/*.png',
                keepAll              : true,
                alwaysLinkToLastBuild: true,
                allowMissing         : true
            ])
        }
    }
}
