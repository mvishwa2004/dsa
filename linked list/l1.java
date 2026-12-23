import java.util.Collections;
import java.util.LinkedList;
class l1{
    public static void main(String args[]){

        //add the element
        LinkedList<String>a=new LinkedList<>();
        a.add("vishwa");
        a.add("sasi");
        a.add("giri");
        a.add("mani");
        a.add("nidish");
        a.add(1,"raja");
        System.out.println("add the element:"+a);

        //update the element
        a.set(1,"sudharasan");
        System.out.println("update the elemnent:"+a);

        //GET METHOD
        System.out.println("get method:"+a.get(0));

        //remove the element

        a.remove(2);
        a.remove("mani");
        System.out.println("remove the element:"+a);

        //add first
        a.addFirst("selva");
        System.out.println("add first:"+a);

        //add last
        a.addLast("rahul");
        System.out.println("add last:"+a);

        //CLONE
        LinkedList a1=new LinkedList();
        a1=(LinkedList)a.clone();
        System.out.println("clone:"+a1);

        //CONTRAINS
        System.out.println("contrains:"+a1.contains("selva"));
        

        //DECENDING ORDER
        System.out.print("decending order:");
        for(int i=a1.size()-1;i>=0;i--){
            System.out.print(a1.get(i)+" ");
        }
        System.out.println();
        //clear the element

        a.clear();
        System.out.println("clear the element:"+a);

        //ADDALL ELEMENT
        LinkedList<String>b1=new LinkedList<>();
        b1.add("vinoth");
        b1.add("rishi");
        


        LinkedList<String>b2=new LinkedList<>();
        
        
        b2.add("5");
        b2.add("4");
        b2.add("3");
        b2.add("2");
        b2.add("1");
        b1.addAll(b2);
        System.out.println("addall element:"+b1);

        //SORT THE NUMBER

        Collections.sort(b2);
        System.out.println(b2);

        //iteration of element
        LinkedList<Integer>c=new LinkedList<Integer>();
        System.out.print("iteration of an element:");
        
        c.add(1);
        c.add(2);
        c.add(3);
        c.add(4);
        c.add(5);
        for(int i=0;i<c.size();i++){
            System.out.print(+c.get(i)+" ");
        }

      
    }
}