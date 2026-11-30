import java.util.Deque;
import java.util.Queue;
import java.util.Stack;
import java.util.LinkedList;

public class PalinList {
   // Use a queue and stack to determine whether the string
   // represents a palindrome.
   
   private Queue<String> letterQ; 
   private Stack<String> otherLQ;

   
   public static boolean isPalin(String list) {
      letterQ = new LinkedList<String>();
      otherLQ = new Stack<String>();

      return false;
   }
   
   
   
   
   
   
   /* Once you've implemented isPalin using a stack and queue,
    * try to do so using just a stack. Then try using a deque.
    */
}