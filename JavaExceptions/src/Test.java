public class Test {


    //Exceptions in java
    // Syntax
    // Logical error
    // Run time error



// NOTE - every class extends Object class
// When we print the object then by default toString method is run

    public static void main(String args[]){

        int []numerators = {10,200,30,40};
        int []denominator= {1,2,0,4};

//        for(int i=0;i<numerators.length;i++){
//            System.out.println(divide(numerators[i],denominator[i]));
//        }

        // Index out of bounds exception
//        for(int i=0;i<10;i++){
//            System.out.println(divide(numerators[i],denominator[i]));
//        }

        for(int i=0;i<10;i++){
            try{
                System.out.println(divide(numerators[i],denominator[i]));
            }catch(Exception e){
                System.out.println(e);
            }
        }




        System.out.println("Good Job");

    }

    public static int divide(int a,int b) {
        //return a/b;

        //CASE 1

//        try{
//            return a/b;
//        }
//        catch (ArithmeticException e){
//           System.out.println(e);
//            return -1;
//
//        }

        //CASE 2
//        try{
//            return a/b;
//        }
//        catch (RuntimeException e){   // we can write Exception also because these classes are in hierarchy
//            System.out.println(e);
//            return -1;
//
//        }

        //CASE 3
//        try{
//            Test obj =null;
//            return a/b;
//
//        }catch (Exception e){
//            System.out.println(e);
//            return -1;
//        } catch (NullPointerException e){
//            System.out.println("Null pointer exceptin e");
//        } catch (ArithmeticException e){
//            System.out.println("Arithmetic Exception");
//        }
//        NOTE- This will give error because the parent class Exception is catching all the error before the child class


        //CASE 4
//        try{
//            Test obj =null;
//            return a/b;
//
//        }catch (NullPointerException e){
//            System.out.println("Null pointer exception e");
//            return -1;
//        } catch (ArithmeticException e){
//            System.out.println("Arithmetic Exception");
//            return -1;
//        }
//        catch (Exception e){
//            System.out.println(e);
//            return -1;
//        }

        //CASE 5
        try{
            Test obj =null;
            return a/b;

        }catch (NullPointerException | ArithmeticException e){
            System.out.println("Null pointer exception e");
            return -1;
        }
        catch (Exception e){
            System.out.println(e);
            return -1;
        }



    }
    // This program will run except some cases. So we will handle some exceptions.
    // The exception handling is a way to handle the runtime errors so that the normal flow of the application can be maintained.
    // Exception is an event that disrupts the normal flow of the program. It is an object which thrown at runtime.

}
