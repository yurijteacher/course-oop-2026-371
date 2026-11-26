package ua.com.kisit.unit10.association.many_to_many.v2;

import java.util.HashSet;
import java.util.Set;

public class Role {

    private Long id;
    private String name;

    private Set<RolesHasUsers> rolesHasUsersSet = new HashSet<>();

    public Set<RolesHasUsers> getRolesHasUsersSet() {
        return rolesHasUsersSet;
    }

    public void setRolesHasUsersSet(Set<RolesHasUsers> rolesHasUsersSet) {
        this.rolesHasUsersSet = rolesHasUsersSet;
    }

    public Role() {
    }

    public Role(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Role{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
