// List the three pipelines you want
def pipelines = [
  [ name: 'Pipeline A', git: 'git@your-git:org/pipeline-a.git' ],
  [ name: 'Pipeline B', git: 'git@your-git:org/pipeline-b.git' ],
  [ name: 'Pipeline C', git: 'git@your-git:org/pipeline-c.git' ]
]

// (Optional) group them in a folder
folder('primary-pipelines') {
  description('Three simple git-clone pipelines')
}

pipelines.each { p ->
  pipelineJob("primary-pipelines/${p.name}") {
    displayName(p.name)
    description("Clones ${p.git}")

    parameters {
      // pre-seed each job with its own repo URL
      stringParam('GIT_REPO', p.git, 'Git URL to clone')
    }

    definition {
      cpsScm {
        scm {
          git {
            remote {
              url('git@your-git:org/ci-pipeline.git')
              credentials('ssh-creds-id')
            }
            branches('main')
          }
        }
        // point at the primary Jenkinsfile
        scriptPath('Jenkinsfile.primary')
      }
    }
  }
}

