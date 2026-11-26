package ua.com.kisit.unit9.jdbc_driver;

import java.util.List;

public class PostgresDriver implements DriverJdbc{

    @Override
    public Object getConnection(String ulr, String username, String password) {
        return "get connection to Postgres Server";
    }

    @Override
    public void execute(Object obj) {
        System.out.println("execute :" + obj);
    }

    @Override
    public void executeUpdate(Object obj) {
        System.out.println("execute :" + obj);
    }

    @Override
    public List<Object> selectAll() {
        return List.of("List");
    }
}
