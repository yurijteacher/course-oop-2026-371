package ua.com.kisit.unit10.association.many_to_many.v1;

import java.util.HashSet;
import java.util.Set;

public class Test {

    static void main() {

        Role role1 = new Role(1L,"admin");
        Role role2 = new Role(2L,"manager");
        Role role3 = new Role(3L, "user");

        Set<Role> roleSet = new HashSet<>();
        roleSet.add(role1);
        roleSet.add(role2);

        User user = new User("Vasya", "1234");
        user.setRoles(roleSet);

        User user2 = new User("Ivanka", "4321");

        Set<User> users = new HashSet<>();
        users.add(user);
        users.add(user2);

        role1.setUsers(users);

        System.out.println(role1);


    }

}
