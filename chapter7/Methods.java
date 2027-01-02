package chapter7;

public class Methods {

    static void welcome(){
        System.out.println("Welcome to java");
    }

    public static void multiply(int number , int number2){
        System.out.println(number * number2);
    }

    public static void main(String[] args) {
        // for(int i = 0; i < 5; i++){
        //     welcome();
        // }

       multiply(5 , 10);
      
    }
}
