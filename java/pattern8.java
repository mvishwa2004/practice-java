public class pattern8 {
public static void main(String args[]){
        int n=7;
        for(int i=1;i<=7;i++){
            for(int j=1;j<=n;j++){
             
                if(i==1||j==4||i==7){
                    
                     if((i==1&&j==4)||(i==7&&j==4)){
                
                    System.out.print("*");
                }
                else{
                        System.out.print(" ");
                }  
                }
             
            }
            System.out.println();
        }
    }
}
