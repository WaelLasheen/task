public class RegularUser extends User {
    RegularUser(int id, String name){
        super(id,name);
    }
    @Override
    String role() {
        return "I'm a regular user";
    }
}
