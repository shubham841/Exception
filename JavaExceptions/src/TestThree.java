import java.io.FileNotFoundException;
import java.io.FileReader;

public class TestThree {

    public static void main(String args[]) throws FileNotFoundException{
        //UNCHECKED EXCEPTION - it will occur at runtime
//        Student obj = null;
//        obj.setId(123);


        // CHECKED EXCEPTION - it will occur at compile time
//        FileReader fileReader = new FileReader("a.txt");  ]
        //it will give file not found error

        // SOLUTIONS
        // Sol 1 - use try catch block
//
//        try{
//
//        }catch (){
//
//        }
        //SOL 2 - Throws keywords
        // use in method signature
//        public static void method() throws FileNotFoundException{
//            FileReader fileReader = new FileReader("a.txt");
//        }

        method1();


    }


    //Throws keyword
    public  static void method2() throws FileNotFoundException{
        method1();
    }


    public static void method1() throws FileNotFoundException{
//        FileReader fileReader = new FileReader("a.txt");
        try{
            FileReader fileReader = new FileReader("a.txt");
        }catch (FileNotFoundException e){
            System.out.println("File Not Found");
            throw new FileNotFoundException("oops");
        }
    }















}
