package api;

public class User
{

    private String username,password,role;

    public User(String username,String password,String role)
    {
        this.username=username;
        this.password=password;
        this.role=role;
    }

    public void setUserName(String username)
    {
        this.username=username;
    }

    public void setPassword(String password)
    {
        this.password=password;
    }

    public void setRole(String role)
    {
        this.role=role;
    }

    public String getUserName()
    {
        return username;
    }

    public String getPassword()
    {
        return password;
    }

    public String getRole()
    {
        return role;
    }

    public boolean CheckGivenInformation(String rightName, String rightPassword)
    {
        return (username==rightName && password==rightPassword);

    }
    public boolean validateCredentials(String password) {
        return this.password.equals(password);
    }





















}
