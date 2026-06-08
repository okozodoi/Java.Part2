//Fix this Set. It should contain 3 Objects

package Part2;

import java.util.HashSet;

import java.util.Set;


public class Task2 {


    static class User {
        private String name;
        private int age;


        public User(String name, int age) {
            this.name = name;
            this.age = age;

        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null) return false;
            if (getClass() != obj.getClass()) return false;
            User other = (User) obj;
            return this.age == other.age
                    && this.name.equals(other.name);
        }

        @Override
        public int hashCode() {
            int result = name.hashCode();
            result = 31 * result + Integer.hashCode(age);
            return result;
        }
    }



    public static void main(String[] args) {

        Set<User> users = new HashSet<>();

        users.add(new User("Max", 27));

        users.add(new User("Veronika", 20));

        users.add(new User("Denis", 30));

        users.add(new User("Max", 27));



        if (users.size() == 3) {

            System.out.println("System works well!");

        } else {

            throw new RuntimeException("Users set size should be 3!");

        }

    }

}