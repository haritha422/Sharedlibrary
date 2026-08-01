def gitdownload(repo) 
{
    git "https://github.com/IntelliqDevops/${repo}.git"
}
def build()
{
    sh "mvn package"
}
def deploy(jobname,privateid,context)
{
    sh "scp /var/lib/jenkins/workspace/${jobname}/webapp/target/webapp.war ubuntu@${privateid}:/var/lib/tomcat10/webapps/${context}.war"
}
def testing(jobname)
{
    sh "java -jar /var/lib/jenkins/workspace/${jobname}/testing.jar"
}

