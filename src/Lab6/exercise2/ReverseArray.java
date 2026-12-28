package Lab6.exercise2;



public class ReverseArray {
    public static void reverseArray(int[] arr,int left,int right){
        //write the base case
        if(left>=right){
            return;
        }

        int temp = arr[left];
        //moving the value at the right index to the left index
        arr[left] = arr[right];
        arr[right] = temp;
        reverseArray(arr,left+1,right-1);







    }
    public static void displayArray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

    System.out.println();
    }
    public static void main(String[] args) {
        //Creating numbers array
        int[] numbers={10,20,30,40,50};
        System.out.println("Original array:");
        displayArray(numbers);
        //Calling reverseArray
        reverseArray(numbers,0,numbers.length-1);
        System.out.println("Reversed array:");
        displayArray(numbers);

    }






}


//Found the Time complexity and explain: The time complexity is O(n).
// In each recursive call, the method swaps two elements and
// moves closer to the middle because of that the time complexity is O(n).
