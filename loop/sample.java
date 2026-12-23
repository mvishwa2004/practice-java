class sample{
  public static void main(String args[]){
    int[] a = {1, 2, 2, 3, 3, 4};
    boolean name=false;
    for(int i=0;i<a.length;i++){
        for(int j=0;j<i;j++){
            if(a[i]==a[j]){
                name=true;
                break;
            }
        }
        if(!name){
        System.out.print(a[i]);
    }
    }
    
  }
}


