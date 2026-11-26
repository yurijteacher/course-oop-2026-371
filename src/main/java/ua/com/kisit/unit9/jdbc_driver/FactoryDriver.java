package ua.com.kisit.unit9.jdbc_driver;

public class FactoryDriver {

    public DriverJdbc getDriver(String name){

        DriverJdbc driverJdbc = null;

        //jdbc = jdbc:mysql://localhost:5432/mydb

        switch (name){

            case ("MySQL"):
                driverJdbc = new MySQLDriver();
                break;
            case ("Postgres"):
                driverJdbc = new PostgresDriver();
                break;
            case ("Oracle"):
                driverJdbc = new OracleDriver();
                break;
        }

        return driverJdbc;
    }

}
