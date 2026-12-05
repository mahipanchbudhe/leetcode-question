
//@ merge 2 sorted list by linked list


class ListNode{

    int data;
    ListNode next;
     ListNode(int data){
        this.data=data;
        this.next=null;
     }}
     class Solution{
        public ListNode mergeTwoLists(ListNode list1,ListNode list2){
            if(list1==null){
                return list2;
            }
            if(list2==null){
                return list1;
            }
            ListNode head;
            if(list1.data <=list2.data){
                head=list1;
                list1=list1.next;

            }else{
                head=list2;
                list2=list2.next;
            }
            ListNode temp=head;

            while(list1 !=null && list2 !=null){

                if(list1.data <= list2.data){
                    temp.next= list1;
                    list1=list1.next;
            }else{
                temp.next=list2;
                list2=list2.next;
            }
            temp=temp.next;
        }
        if(list2 != null){
            temp.next=list2;
        }
        return head;
        }}
        public class Main{
            public static void main (String []args){
                Solution obj=new Solution();
                //list 1 hai yehh 
                ListNode list1= new ListNode(1);
                list1.next=new ListNode(2);
                list1.next.next=new ListNode(4);
                //list 2 hai yehh
                ListNode list2=new ListNode(1);
                list2.next=new ListNode(3);
                list2.next.next=new ListNode(4);

            ListNode result = obj.mergeTwoLists(list1,list2);
            
            while(result !=null){
                System.out.println(result.data + " ");
                result=result.next;
            }


            }
        }











