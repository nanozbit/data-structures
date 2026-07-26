
class Node {

  Node next;
  int data;

  public Node(int data) {
    this.data = data;

  }

  public static void print(Node head) {

    Node temp = head;

    while (temp != null) {
      System.out.println("Node: " + temp.data);
      temp = temp.next;
    }
  }

  public static void main(String[] args) {
    Node node = new Node(10);
    Node node1 = new Node(11);
    Node node2 = new Node(12);
    
    node1.next = node2;
    node.next = node1;
    
    print(node);
  }
}
