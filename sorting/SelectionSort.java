class SelectionSort {
    public static void main(String args[]){
        int[]arr={7,12,9,11,3};
        for(int i=0;i<arr.length;i++){
            int midindex=i;
            for(int j=1+i;j<arr.length;j++){
                if(arr[j]<arr[midindex]){
                     midindex=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[midindex];
            arr[midindex]=temp;
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
    }
}