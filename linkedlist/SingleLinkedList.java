
class SingleLinkedList {

  static class LinkedList {

    private Node head;

    class Node {
      Node next;
      int data;

      public Node(int data) {
        this.data = data;
      }
    }

    public void add(int data) {

      Node node = new Node(data);

      if (head == null) {
        head = node;
        return;
      }

      Node temp = head;

      while (temp.next != null) {
        temp = temp.next;
      }

      temp.next = node;
    }

    public void insertAtStart(int data) {
      Node node = new Node(data);

      if (head == null) {
        head = node;
        return;
      }

      Node temp = head;

      head = node;
      head.next = temp;
    }

    public void insertAt(int data, int index) {

      if (index == 0) {
        insertAtStart(data);
        return;
      }

      Node current = head;

      int i = 1;
      while (current != null && i < index - 1) {
        current = current.next;
        i++;
      }

      if (current == null) {
        System.out.println("Limit is rebase");
        return;
      }

      Node node = new Node(data);

      node.next = current.next;
      current.next = node;
    }

    public void delete(int index) {
      if (index == 0) {
        head = head.next;
        return;
      }

      Node current = head;
      Node prev = null;
      int i = 1;
      while (current != null && i < index - i) {
        prev = current;
        current = current.next;
        i++;
      }

      if (current == null) {
        return;
      }

      prev.next = current.next;
      current = null;
    }

    public void print() {

      if (head == null) {
        System.out.println("Single linked list is Empty");
        return;
      }

      Node temp = head;

      while (temp != null) {
        System.out.println(temp.data);
        temp = temp.next;
      }

    }

  }

  public static void main(String[] args) {
    LinkedList list = new LinkedList();

    list.print();

    System.out.println("Insert At End");
    list.add(1);
    list.add(2);
    list.add(3);

    list.print();
    System.out.println("Insert At Start");
    list.insertAtStart(0);
    list.print();

    System.out.println("Insert At Nth position");
    list.insertAt(10, 2);
    list.insertAt(5, 4);
    list.print();

    System.out.println("Delete At 4th position");
    list.delete(4);
    list.print();
    
    System.out.println("Reverse Array");
    
  }
}
