class sample{

    public static void main(String args[]){
       int arr[]={1,5,2,5,8,9,9,9,9};
       int arr1[]={1,2,4,6,8};
       int arr2[]={2,4,5,6};

       findDpulicare(arr);
       removeDuplicate(arr);
       countduplicate(arr);
       printarray(arr,"mainArray");
       
       MergeArray(arr1,arr2);
        
       
    }
    public static void findDpulicare(int arr[]){
       
        for(int i=0;i<arr.length;i++){
        for(int j=1+i;j<arr.length;j++){
            if(arr[i]==arr[j]){
                System.out.println("Duplicate found");
                return;
            }

        }
        
       }
    }
    public static void removeDuplicate(int arr[]){
         for(int i=0;i<arr.length;i++){
        for(int j=1+i;j<arr.length;j++){
            if(arr[i]==arr[j]){
                arr[j]=-1;
            }

        }
        
       }
       

    }
    public static void countduplicate(int arr[]){
        int count=0;
         for(int i=0;i<arr.length;i++){
            if(arr[i]==-1){
                count++;
            }
                
        
       }
       System.out.println("Duplicate count : " + count);
        
    }
    public static void printarray(int arr[],String label){
        System.out.print(label +": ");
        int i=0;
        while(i<arr.length){
            System.out.print(arr[i]+" ");
            i++;
        }
        System.out.println();
        }
        public static void MergeArray(int arr1[],int arr2[]){
            int i=0;
            int j=0;
            int[] arr3=new int[arr1.length+arr2.length];
            int k=0;
            while(i<arr1.length&&j<arr2.length){
                if(arr1[i]<arr2[j]){
                    arr3[k]=arr1[i];
                    k++;
                    i++;
                }
                else{
                    arr3[k]=arr2[j];
                    k++;
                    j++;

                }

            }
            while(j<arr2.length)
                arr3[k++] =arr2[j++];
            
            
            while(i<arr1.length)
                arr3[k++]=arr1[i++];
            printarray(arr3,"Merged Array");
            
        }

            
}
       

       
