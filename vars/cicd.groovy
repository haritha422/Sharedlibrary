def gitdownload(String repo) {
    git branch: 'main',
        url: "https://github.com/haritha422/${repo}.git"
}
