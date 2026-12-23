class sample{
    public static void main(String args[]){
         int[]arr={2,1,4,8,4,0,-4,2,5,-3,1,0,0,-5,5,9};
        int[]arr1={1,2,3,4,2,1,5};
        printall(arr);
        sumall(arr);
        maximum(arr);
        minimum(arr);
        counteven(arr);
        sumevennumber(arr);
        countodd(arr);
        sumoddnumber(arr);
        serachnumber(arr);
        searchindexnumber(arr);
        reverse(arr);
        copyofarray(arr);
        countpossnegzero(arr);
        findduplicate(arr);
        removeduplicatenumber(arr1);
        
    }
    public static void printall(int[]arr){
        System.out.print("print all element:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void sumall(int[]arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        System.out.println("sum of array:"+sum);
        System.out.println("average of array:"+sum/arr.length);
        System.out.println("lengt of array"+arr.length);
    }
    public static void maximum(int[]arr){
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("maxium of array:"+max);
    }
    public static void minimum(int[]arr){
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("minimum of array:"+min);
    }
    public static void counteven(int[]arr){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                count++;
                
            }
            
        }
       System.out.println("count even number:"+count);
        
    }
    public static void sumevennumber(int[]arr){
        int even=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even=even+arr[i];
               
            }
        }
         System.out.println("sum even number:"+even);
    }
    public static void countodd(int[]arr){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2!=0){
                count++;
            }
            
        }
        System.out.println("count odd number:"+count);
    }
    public static void sumoddnumber(int[]arr){
        int odd=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2!=0){
                odd=odd+arr[i];
               
            }
        }
         System.out.println("sum odd number:"+odd);
    }
    public static void serachnumber(int[]arr){
        int target=8;
        boolean found=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                found=true;
            }
        }
        if(found){
            System.out.println("element is found");
        }
        else{
            System.out.println("element is not found");
        }
    }
    public static void searchindexnumber(int[]arr){
        int index=0;
        int target=8;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                index=i;
            }
        }
        System.out.println("index of an element:"+index);
    }
    public static void reverse(int[]arr){
        System.out.print("reverse of an element:");
        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void copyofarray(int[]arr){
        System.out.print("copy of array:");
        int[] arr1=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            arr1[i]=arr[i];
        }
        for(int i=0;i<arr1.length;i++){
            System.out.print(arr1[i]+" ");
        }
        System.out.println();
    }
    public static void countpossnegzero(int[]arr){
        int poss=0;
        int neg=0;
        int zero=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                neg++;
            }
            else if(arr[i]>0){
                poss++;
            }
            else{
                zero++;
            }
        }
        System.out.println("count posstive number:"+poss);
        System.out.println("count negative number:"+neg);
        System.out.println("count zero number:"+zero);
    }
    public static void findduplicate(int[]arr){
        boolean found =false;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    found=true;
                }
            }
        }
        if(found){
            System.out.println("duplicate element");
        }
        else{
            System.out.println("not duplicate element");
        }
    }
    public static void removeduplicatenumber(int[]arr1){
       
        for(int i=0;i<arr1.length;i++){
            for(int j=i+1;j<arr1.length;j++){
                if(arr1[i]==arr1[j]){
                    arr1[j]=-1;
                }
            }
        }
        
        for(int i=0;i<arr1.length;i++){
            if(arr1[i]!=-1){
                System.out.print(arr1[i]+" ");
            }
        }
        System.out.println();
       
    }
    
    
}   

