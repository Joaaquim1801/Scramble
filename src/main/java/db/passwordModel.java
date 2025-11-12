package db;

public class passwordModel {
    private String password;
    private String createAt;
    private int id;

    public passwordModel(){

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCreateAt() {
        return createAt;
    }

    public void setCreateAt(String createAt) {
        this.createAt = createAt;
    }

    @Override
    public String toString(){
        return "password: " + password + "\tCreate At: " + createAt;
    }
}
