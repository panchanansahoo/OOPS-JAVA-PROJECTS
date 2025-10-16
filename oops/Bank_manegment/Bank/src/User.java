
import java.time.LocalDate;

public class User {
    String UserId;
    String UserName;
    LocalDate DoB;
    int MobileNo;

     User [] users;

    public User(int NoOfUser){
        this.users = new User[NoOfUser];
    }


   
}
