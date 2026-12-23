import java.util.Arrays;
public class sample2 {
    
    public static void main(String args[]){
      int[]arr={50,20,70,10,80,30,40};
      for(int i=0;i<arr.length-1;i++){
        for(int j=0;j<arr.length-i-1;j++){
            if(arr[j]>arr[j+1]){
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }
      }
      
        System.out.print(Arrays.toString(arr));
      
    }
}
