package ua.com.kisit.unit9.jdbc_driver;

import java.util.List;

public interface DriverJdbc {

    Object getConnection(String ulr, String username, String password);

    void execute(Object obj);

    void executeUpdate(Object obj);

    List<Object> selectAll();


}
