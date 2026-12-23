class sample3 {
  public static void main(String args[]){

    for(int i=1;i<=1000;i++){
      
    boolean found=true;
    
    for(int j=2;j<=Math.sqrt(j);j++){
      if(i%j==0){
        found=false;
      }
    }
    if(found){
      System.out.println(i);
    }
    }
    
    
  }
}