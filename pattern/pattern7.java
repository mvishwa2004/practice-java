class pattern7{
   public static void main(String args[]){
    int n=7;
    for(int i=1;i<=n;i++){
        for(int j=1;j<=n;j++){
            if(i==1||i==n||i==4||j==1&&i==2||j==1&&i==3||i==5&&j==7||i==6&&j==7){
                System.out.print("*");
            }
            else{
                System.out.print(" ");
            }
             
            
            
        }
        System.out.println();
    }
 }
}

// class sample{
//     public static void print(int n){
//         for(int i=1;i<=6;i++){
//             System.out.print("*");
//         }
//         System.out.println();
   
        
//     }
//      public static void print1(int n){
//             for(int i=1;i<=2;i++){
//                 System.out.println("*");
//             }
//         }
//         public static void print2(int n){
//             for(int i=1;i<=n;i++){
//                 for(int j=1;j<=5;j++){
//                     System.out.print(" ");
//                 }
//                 for(int j=1;j<=1;j++){
//                     System.out.print("*");
//                 }
//                 System.out.println();
//             }
//         }
//     public static void main(String args[]){
//         print(6);
//         print1(2);
//         print(6);
//         print2(2);
//         print(6);
       
        
//     }
// }