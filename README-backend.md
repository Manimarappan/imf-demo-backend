Backend (Maven, Struts2) instructions:
1. Update MySQL connection in com.example.dao.UserDAO (URL, username, password).
2. Build WAR:
   mvn clean package
   This creates target/imf.war
3. Deploy imf.war to Tomcat (copy to TOMCAT_HOME/webapps/) and start Tomcat.
4. API endpoint exposed at: http://localhost:8080/imf/users
