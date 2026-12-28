package Lab4.exercise2;

public class EquationReverser {

    public static String reverseEquation(String equation) { // why the method is static?
        // create the object of the TokenStack class
        TokenStack stack = new TokenStack();


        int i = 0;

        // TODO 1: Traverse the equation from left to right.
        // Push numbers and operators onto the stack.
        while (i < equation.length()) {
            char ch = equation.charAt(i);

            // TODO 2: If the current character is a digit,
            //Remember the beginning of the number and Move forward until the number ends.
            if (Character.isDigit(ch)) {
                int start = i;
                while (i < equation.length() && Character.isDigit(equation.charAt(i))) {
                    i++;

                }
                // Push the whole number as one item.
                stack.push(equation.substring(start, i));
            }
            // Push the whole number as one item.


            // TODO 3: Otherwise, push the operator.
            else {
                stack.push(String.valueOf(ch));
                i++;
            }
        }

        // TODO 4: Pop all items from the stack and append
        //         them to a StringBuilder. (Pop items to construct the reversed equation.)
        //String Builder= new StringBuilder() creates an empty builder. Each append() adds a character to it.
        StringBuilder reversed = new StringBuilder();
        while(!stack.isEmpty()){
            reversed.append(stack.pop());
        }



        return reversed.toString();
    }
}


//why the method is static?
//reverseEquation()  The method is static because it does not need any object variables from the class
// It only uses the equation string that we give to it