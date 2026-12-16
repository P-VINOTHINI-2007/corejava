package recursion.datastructure;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
    }
}
    class CircularLinkedList{
    Node head;
    Node tail;
    void insertBegining(int data){
        Node nn=new Node(data);
        if(head==null){
            head=nn;
            tail=nn;
            tail.next=head;
            return;
        }
        nn.next=head;
        head=nn;
        tail.next=head;
    }
    void insertEnding(int data){
        Node nn=new Node(data);
        if(head==null){
            head=nn;
            tail=nn;
            tail.next=head;
            return;
        }
        tail.next=head;
        tail=nn;
        tail.next=head;

    }
    void insertPosition(int data,int pos){
        if(pos<1){
            System.out.print("Invalid position");
            return;
        }
        if(pos==1){
            insertBegining(data);
            return;
        }
        if(head==null) return;
        
        
       Node temp=head;
       for(int i=1;i<pos-1;i++){
        temp=temp.next;
        if(temp==head)return;
       }
       Node nn=new Node(data);
       nn.next=temp.next;
       temp.next=nn;
    }
    void deleteBeginig(){
        if(head==null) return;
        if(head==tail){
            head=null;
            tail=null;
            return;

        }
         head=head.next;
         tail.next=head;
    }
    void deleteEnd(){
        if(head==null) return;
        if(head==tail){
            head=null;
            tail=null;
            return;
    }
    Node temp=head;
    while(temp.next!=tail){
        temp=temp.next;

    }
    tail=temp;
    tail.next=head;


}
    void display(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        Node temp=head;
       do{
        System.out.print(temp.data+"->");
        temp=temp.next;

       }
       while(temp!=head);

       System.out.println("(connected with head)");
    }
}



public class circular {
    public static void main(String[]args){
        CircularLinkedList cll=new CircularLinkedList();
        cll.insertBegining(10);
        cll.insertBegining(20);
        cll.insertBegining(30);
        cll.insertBegining(40);
        cll.insertBegining(50);
        cll.insertPosition(25, 3);
        // cll.deleteBeginig();
        cll.deleteEnd();
        cll.display();
    }
    
}
