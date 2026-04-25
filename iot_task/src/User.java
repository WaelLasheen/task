public abstract class User {
    private int id;
    private String name;
    public User(int id , String name){
        this.id = id;
        this.name = name;
    }

    public int id(){
        return  id;
    }

    public String name(){
        return name;
    }

    abstract String role();

    @Override
    public String toString() {
        return id + " - " + name + " - " + role();
    }
}
