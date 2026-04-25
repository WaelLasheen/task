public class AdminUser extends User {
    AdminUser(int id, String name){
        super(id,name);
    }
    @Override
    String role() {
        return "I'm a admin user";
    }
}

