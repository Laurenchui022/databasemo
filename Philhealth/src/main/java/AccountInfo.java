public class AccountInfo {
    private int id;
    private String philhealthID;
    private String email;

    public AccountInfo(int id, String philhealthID, String email) {
        this.id = id;
        this.philhealthID = philhealthID;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getPhilhealthID() {
        return philhealthID;
    }

    public String getEmail() {
        return email;
    }
}
