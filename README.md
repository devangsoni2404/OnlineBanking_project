        # OnlineBanking (JSP + Servlet + JDBC + MySQL)

Full project ready to deploy on Apache Tomcat.

## How to use
        1. Import this folder into Eclipse as a Dynamic Web Project or build with your preferred tool.
        2. Put the MySQL JDBC connector (mysql-connector-java.jar) in Tomcat's `lib` folder.
        3. Create the `banking_system` database and run `db/schema.sql`.
        4. Update DB credentials in `src/com/bank/dao/DBConnection.java`.
        5. Build WAR and deploy to Tomcat. Access: http://localhost:8080/OnlineBanking/

