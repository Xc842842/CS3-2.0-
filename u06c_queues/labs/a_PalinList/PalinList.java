import java.util.Deque;
import java.util.Queue;
import java.util.Stack;
import java.util.LinkedList;

public class PalinList {
   // Use a queue and stack to determine whether the string
   // represents a palindrome.
   
   //I decided to implement it with just a stack, just felt more natural

   public static boolean isPalin(String list) {
      String[] arr = list.split(" ");
      Stack<String> otherLQ = new Stack<String>();      
      String forward = "";
      String backward = "";
      for(String x : arr)
      {
         forward += x;
         otherLQ.push(x);

      }
      
      while(!otherLQ.isEmpty())
      {
          backward += otherLQ.pop();
          
      }
      if(backward.equals(forward))
      {
          return true;
      }
      
      return false;
   }
   
   
   
   
   /* Once you've implemented isPalin using a stack and queue,
    * try to do so using just a stack. Then try using a deque.
    */
}
