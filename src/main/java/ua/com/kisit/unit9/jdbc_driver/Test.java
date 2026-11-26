package ua.com.kisit.unit9.jdbc_driver;

public class Test {

    static void main() {

        DriverJdbc driverJdbc = new FactoryDriver().getDriver("MySQL");
        System.out.println(driverJdbc.getConnection("jdbc:mysql://localhost:5432/mysql", "root", "1234"));

        driverJdbc.execute("insert ...");
        driverJdbc.executeUpdate("update ...");

        DriverJdbc driverJdbc2 = new FactoryDriver().getDriver("Postgres");
        System.out.println(driverJdbc2.getConnection("jdbc:postgres://localhost:5432/mydb", "root","111"));
    }

}
