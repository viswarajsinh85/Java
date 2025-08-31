public class prac6_2 {

    
        public static void main(String[] args) {
            try {
                // Code that might raise exceptions
                int[] numbers = {1, 2, 3, 4, 5};
                int index = 7;
                int value = numbers[index];
     
                String inputNumber = "abc";
                int number = Integer.parseInt(inputNumber);
     
                String str = null;
                System.out.println(str.length());
            } catch (ArrayIndexOutOfBoundsException | NumberFormatException | NullPointerException e) {
                // Handle multiple exceptions with one catch block
                System.out.println("Caught specific exception: " + e.getMessage());
            } catch (Exception e) {
                // Handle any other unexpected exceptions
                System.out.println("Unexpected exception occurred: " + e.getMessage());
            } finally {
                // Code that always executes, regardless of exceptions
                System.out.println("Finally block executed.");
            }
     
            System.out.println("Program execution completed.");
        }
     }
     
