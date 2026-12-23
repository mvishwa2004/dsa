class sample{
    public static void main(String args[]){
        int[]arr={1,2,3,4,5,6};
        int[]arr1={1,2,3,2,2,4,5,0};
        int[]arr3={1,2,1,3,6,5};
        int[]arr2={5,1,0,2,8,0,0,6,7,4};
        LinerSearch(arr);
        BinarySearch(arr);
        CountOccurrences(arr1);
        FirstOccurrence(arr1);
        LastOccurrence (arr1);
        DupilcateNumber(arr1);
        ElementExists(arr);
        PeakElement(arr3);
        //sorting
        BubbleSort(arr3);
    }
    public static void LinerSearch(int[]arr){
        int target=3;
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                index=i;
            }
        }
        System.out.println("linear search:"+index);
    }
    public static void BinarySearch(int[]arr){
        int target = 4;

        int left = 0;
        int right = arr.length - 1;
        int index = -1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == target) {
                index = mid;
                break;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println("binary search: " + index);

    }
    public static void CountOccurrences(int[]arr1){
        int count=0;
        int target=2;
        for(int i=0;i<arr1.length;i++){
            
                if(arr1[i]==target){
                    count++;
                }
        
        }
        System.out.println("CountOccurrences :"+count);
    }
    public static void FirstOccurrence(int[]arr1){
        int target=2;
        int index=0;
        for(int i=0;i<arr1.length;i++){
            if(arr1[i]==target){
                index=i;
                break;
            }
        }
        System.out.println("FirstOccurrence:"+index);
    }
    public static void LastOccurrence(int[]arr1){
        int target=2;
        int index=0;
        for(int i=arr1.length-1;i>=0;i--){
            if(arr1[i]==target){
                index=i;
                break;
            }
        }
        System.out.println("LastOccurrence:"+index);
    }
    public static void DupilcateNumber(int[]arr1){
        boolean found=false;
     for(int i=0;i<arr1.length;i++){
        for(int j=1+i;j<arr1.length;j++){
            if(arr1[i]==arr1[j]){
                 found=true;
                 System.out.println("duplicate found:"+arr1[i]);
                
                 return;
            }
        }
     }
     if(!found){
        System.out.println("not duplicate element");
     }
        
    
    }
    public static void ElementExists(int[]arr){
        
        int target = 4;

        boolean found = false;

        for (int i=0;i<arr.length;i++) {
            if (arr[i] == target) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Element Exists");
        } else {
            System.out.println("Element Does Not Exist");
        }
    }
    public static void PeakElement(int[]arr3){
        int left = 0;
        int right = arr3.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr3[mid] < arr3[mid + 1]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        System.out.println("Peak Element: " + arr3[left]);
        System.out.println("Peak Index: " + left);
    }
    //sorting
    public static void BubbleSort(int[]arr3){
        System.out.print("buuble sort:");
        for(int i=0;i<arr3.length-1;i++){
            for(int j=i+1;j<arr3.length-1-i;j++){
                if(arr3[j]>arr3[j+1]){
                    int temp=arr3[j];
                    arr3[j]=arr3[j+1];
                    arr3[j+1]=temp;
                }
            }
        }
        for(int i=0;i<arr3.length;i++){
            System.out.print(arr3[i]+" ");
        }
        System.out.println();
    }
}