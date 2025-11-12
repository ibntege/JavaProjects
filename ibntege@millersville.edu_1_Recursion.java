import java.util.Scanner;

public class Recursion {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter choice: ");
		String line = scan.nextLine();
		if (line.equals("queue")) {
			Queue<Integer> q = new Queue<Integer>();
			do {
				System.out.print(":");
				line = scan.nextLine();
				if (line.equals("done"))
					break;
				q.enqueue(Integer.parseInt(line));
			} while (true);
			empty(q);
		} else if (line.equals("math")) {
			System.out.print("Enter a number: ");
			int number = Integer.parseInt(scan.nextLine());
			System.out.println(f(number));
		} else if (line.equals("list")) {
			System.out.print("Enter a list of strings.");
			Node<String> head = null;
			do {
				System.out.print(":");
				line = scan.nextLine();
				if (line.equals("done"))
					break;
				Node<String> newHead = new Node<String>(line);
				newHead.setNext(head);
				head = newHead;
			} while (true);
			head = skipEveryOther(head);
			print(head);
		}
	}

	public static void print(Node<String> head) {
		for (Node<String> n = head; n != null; n = n.getNext()) {
			System.out.println(n.getData());
		}
	}

	public static Node<String> skipEveryOther(Node<String> head) {
		// this method deletes every other node from the list,
		// starting with deleting the first node.
		if (head == null || head.getNext() == null) {
			return null;
		}
		Node<String> n = skipEveryOther(head.getNext().getNext());
		head.getNext().setNext(n);
		return head.getNext();

	}

	public static int f(int number) {
		// this method should be equivalent to the following function:
		// f(n) =
		// 0 if n is 0.
		// 3 * f(n/2) if n is even
		// 3 * f(n/2) + 1 in any other case.
		if (number == 0)
			return 0;

		if (number % 2 == 0)
			return 3 * f(number / 2);

		else {
			return 3 * f(number / 2) + 1;
		}

	}

	public static void empty(Queue<Integer> q) {
		// this method does what the following loop does,
		// but does it using recursion:
		if (q.isEmpty()) {
			return;
		}
		q.enqueue(q.dequeue());
		System.out.println(q.dequeue());
		empty(q);
	}
}
