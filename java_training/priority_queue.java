package java_training;
import java.util.*;
public class priority_queue {
	public static void main(String[] args) {
		PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(30);
        pq.add(10);
        pq.add(20);
        System.out.println("top: "+pq.peek());
        
        pq.poll();
        pq.remove(30);
        System.out.println("top: "+pq.peek());
        
	}

}

