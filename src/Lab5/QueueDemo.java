package Lab5;
public class QueueDemo {

    public static void main(String[] args) {

        String[] students = {
                "Ali", "Ayse", "Mehmet", "Zeynep", "Ahmet",
                "Elif", "Mustafa", "Fatma", "Can", "Ece",
                "Burak", "Deniz", "Emre", "Selin", "Mert",
                "Ceren", "Kerem", "Dilan", "Onur", "Seda"
        };

        // TODO: Create your Queue object with capacity 10.


        // TODO: Insert the first 10 student names into the queue.
        // Use a for loop.


        // TODO: Display the original queue.


        // TODO: Display the queue size.


        // TODO: Display the first student using peek().


        // TODO: Remove three students using dequeue().
        // Display the name of each removed student.


        // TODO: Display the remaining queue.


        // TODO: Display the final queue size.

        //QUESTION: if I want to add the student[11], (because I have dequeue 3 student so there is empty parts in the array)
        // Try the code bellow and give an answer to: why does it give an error? and what can you use to add the 11 student to the array?
        //queue.enqueue(students[11]);
        //System.out.println("Queue Size: " + queue.size());
    }
}