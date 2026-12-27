package Lab4;

public class BracketStack {




        private class Node {
            char data;
            Node next;

            Node(char data) {
                this.data = data;
                this.next = null;
            }
        }

        private Node top;

        public BracketStack() {
            top = null;
        }

        // TODO 1: Add an element to the top of the stack
        public void push(char value) {
            Node newNode = new Node(value);
            // connect newNode to the current top
            newNode.next = top;

            // update top
            top = newNode;

        }

        //  TODO 2: Remove and return the top element
        public char pop() {
            if(isEmpty()) {
                return '\0';
            }
            char data=top.data;
            top=top.next;
            return data;

            // After saving top.data, the new top should be the node that comes after the current top.
        }

        //  TODO 3: Return the top element without removing it
        public char peek() {
            if(isEmpty()) {
                return '\0';
            }

                // Control if the stack is empty; if it is, then return null
                // if not return the data of the top
                return top.data;

        }

        //  TODO 4: Check whether the stack is empty
        public boolean isEmpty() {
            return top == null;
        }
    }


