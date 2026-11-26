package ua.com.kisit.unit10.association.many_to_many.v2;

import java.util.HashSet;
import java.util.Set;

public class User {

    private Long id;
    private String username;
    private String password;

    private Set<RolesHasUsers> rolesHasUsers = new HashSet<>();

    public Set<RolesHasUsers> getRolesHasUsers() {
        return rolesHasUsers;
    }

    public void setRolesHasUsers(Set<RolesHasUsers> rolesHasUsers) {
        this.rolesHasUsers = rolesHasUsers;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
