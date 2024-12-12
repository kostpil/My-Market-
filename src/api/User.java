//ΚΛΑΣΗ ΑΠΟΓΟΝΟΣ ΤΩΝ ADMIN KAI USER
//ΕΤΟΙΜΟ ΑΠΟ ΣΧΟΛΙΑ ΑΓΓΕΛΕ
package api;

public class User
{

    private String username,password,role;

    public User(String username,String password,String role) //Κατασκευαστης για την κλαση User
    {
        this.username=username;
        this.password=password;
        this.role=role;
    }

    //setters και getters για ολα τα ορισματα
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

    public boolean CheckGivenInformation(String rightName, String rightPassword) //ελεγχει αν το username και ο κωδικος που δινονται ειναι σωστα
    {
        return (username.equals(rightName) && password.equals(rightPassword));

    }

    public boolean validateCredentials(String password) //ελεγχει αν ο κωδικος που δινεται ειναι σωστος
    {
        return this.password.equals(password);
    }





















}
