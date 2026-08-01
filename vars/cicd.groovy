def gitdownload(String repo) {
    git branch: 'master',
        url: "https://github.com/haritha422/${repo}.git"
}
