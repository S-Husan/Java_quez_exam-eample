public class exam_task{
    public static void main(String[] args) {
        // int number = 12345;   
        // int sum = 0;
        // int product = 1;

        // while (number > 0) {
        //     int digit = number % 10;   // get last digit
        //     sum += digit;            
        //     product *= digit;        // multiply to product
        //     number = number / 10;        // remove last digit
        // }

        // System.out.println("Sum of digts = " + sum);
        // System.out.println("Product of digits =" + product);



        int num = 15;

        // if (num % 2 == 0 && num %5 == 0){
        //     System.out.println("The integer is devisisble by 2 and 5");
        // }
        // else{
        //     System.out.println("The integer is not devisible by 2 and 5");
        //     }
        if (num % 2 == 0 && num % 5 == 0){
            System.out.println("The integer is devisisble by 2 and 5");
        }
        // else{
        //     System.out.println("The integer is devisable by 5 not 2");
        // }
        else if(num %2 ==0){
            System.out.println("This integere is devisable by 2 not 5");
        }
        else{
            System.out.println("this integer is devisable by only 5 not 2");
        }
       
    }
}






















