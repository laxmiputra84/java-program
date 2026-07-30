package resources.application;

public class properties {
    spring.datasource.url=jdbc:mysql://localhost:3306/bank_db
    spring.datasource.username=root
    spring.datasource.password=1234

    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true

    server.port=8080

    jwt.secret=secretkey
}
