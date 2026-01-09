package h1;

public class H1_main {

	public static void main(String[] args) {
		Node e = new Node(null); 
        Node d = new Node(e);
        Node c = new Node(d);
        Node b = new Node(c);
        Node a = new Node(b);

       
        int dist = distance(a, d);
        System.out.println("Abstand von a zu d: " + dist); // Erwartet: 3
        
       
        System.out.println("Abstand von a zu a: " + distance(a, a)); // Erwartet: 0
    }

   
    public static int distance(Node x, Node y) {
       
        if (x == y) {
            return 0;
        }
        
        
        if (x == null) {
            throw new IllegalArgumentException("y wurde in der Sequenz ab x nicht gefunden.");
        }

        
        return 1 + distance(x.getNext(), y);
 

	}

}
