class minimum{
    public static void main(String args[])
{
    int[]a={8,2,3,9,2,1,4,1};
    int min=a[0];
    for(int i=1;i<a.length;i++){
        while(a[i]<min){
            min=a[i];
        }
    }
    System.out.println(min);
    } 
}