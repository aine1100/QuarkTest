package rw.rca.quark_backend.Exceptions;

public class UserNotFound extends Exception{
    public UserNotFound(){}
    public String userNotFound(){
        return "User not found";
    }

}
