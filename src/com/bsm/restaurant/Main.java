import com.bsm.restaurant.controller.AuthController;
import com.bsm.restaurant.utillities.Jdbc;


void main() {

    Jdbc.getConnection();

    Scanner scr = new Scanner(System.in);

    AuthController Auth = new AuthController(scr);




    IO.println("Select a Option");

    IO.println("For Signup - 1");
    IO.println("For SignIn - 2");




    switch (scr.nextInt()){
        case 1:
            Auth.signUp();

            break;
        case 2:
            IO.println("Sign In...");



            if ( Auth.signIn()){
                IO.println("Home..");
            }
            else{
                IO.println("Login Failled");
            }

            break;
    }










}

