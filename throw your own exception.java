
    class MyCustomException extends Exception {
        public MyCustomException(String message) {
            super(message); // Pass the message to the parent constructor
        }
    }
    
   public class prac6_3  {
        public static void main(String[] args) {
            try {
                throw new MyCustomException("This is my custom exception message.");
            } catch (MyCustomException e) {
                System.out.println("Caught custom exception: " + e.getMessage());
            }
        }
    }
    

