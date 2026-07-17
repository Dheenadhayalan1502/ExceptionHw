import java.util.Scanner;
public class ExceptionMain 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        
             System.out.println("enter the user id");
             String userid=sc.nextLine();
            try
            {
               int id=Integer.parseInt(userid);
               validid(id);
               
            }
          
            catch(InvalidUserIdExceptio e)
                    {
                        System.out.println(e.getMessage());
                    
                    }
             sc.close();
            
        
      
        
    }
    public static void validid(int id)throws InvalidUserIdExceptio
    {
            if (id <= 0) 
            {
            throw new InvalidUserIdExceptio("User ID must be positive");
        }

        System.out.println("Valid User ID: " + id);
    }
    
}
