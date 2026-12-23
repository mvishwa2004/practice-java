import java.util.Arrays;
class SelectionSort{
    public static void main(String args[]){
        int[]a={18,8,12,5,2,6,1};
        
            System.out.println(Arrays.toString(a));
            for(int i=0;i<a.length-1;i++){
                int min=i;
                for(int j=i+1;j<a.length;j++){
                    if(a[j]<a[min]){
                        min=j;
                    }
                }
                int t=a[i];
                a[i]=a[min];
                a[min]=t;
            }
            System.out.println(Arrays.toString(a));
    }
}