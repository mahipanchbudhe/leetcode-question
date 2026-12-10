//find middle node in singly linkedlist


class ListNode{
  int data;
  ListNode next;
   
   ListNode(int val){
    this.data=val;
    this.next=null;

   }
}
public class Main {
    public static void main(String[] args) {
ListNode head=new ListNode(10);
head.next=new ListNode(20);
head.next.next=new ListNode(30);

ListNode slow=head;
ListNode fast=head;

  while(fast !=null && fast.next !=null){
      slow=slow.next;
      fast=fast.next.next;

  }
  System.out.println(slow.data);
    }}