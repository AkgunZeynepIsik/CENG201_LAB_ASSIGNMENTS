package Lab4.exercise2;

public class ReverseEquationDemo {

    public static void main(String[] args) {

        String[] equations = {
                "20-3+5*2",
                "123+45*6",
                "100/25-7"
        };

        //Print the input and output like in the expected output
        for(String eq : equations) {
            String result=EquationReverser.reverseEquation(eq);
            System.out.println("Input:  " + eq);
            System.out.println("Output: " + result);
            System.out.println();
        }
    }
}