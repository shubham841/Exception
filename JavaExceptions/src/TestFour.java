public class TestFour {

    public static void main(String args[]){
//        FINALLY KEYWORD
//        System.out.println(divide(1,0));
        try{
            System.out.println("Inside try block");
            int result = 19/0;
        }catch (ArithmeticException e){
            System.out.println("Exception caught :"+e);
        }finally {
            System.out.println("Inside Finally block");
        }

        //TRY WITH RESOURCES


    }

    public static int divide(int a,int b){
        try{
            return a/b;
        }catch (Exception e){
//           System.out.println(e);
           return -1;
        }
//        System.out.println("Bye");  it will never reach
        finally {
            System.out.println("Bye");
        }
    }
}
