package lab;
    class aNode{
        int val;aNode next;
        aNode(){this.val=0;this.next=null;}
        aNode(int val){this.val=val;this.next=null;}
    }
public class lab {
   static  int count(aNode head){
        int c=0;
        aNode temp=head;
        while(temp!=null){
            c++;
            temp=temp.next;
        }
        return c;

    }
    public static void main(String[]args){
        aNode head=new aNode(1);
        int n=10;
        aNode tail =head;
        for(int i=2;i<=n;i++){
            tail.next=new aNode(1);
            tail=tail.next;
        }
          System.out.println(count(head));

    }
    
}
