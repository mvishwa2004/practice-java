public class deffie {
    public static void main(String args[]){
        int p=10;
        int g=5;
        int x=6;
        int y=8;
        double alice=(Math.pow(g,x))%p;
        double bob=(Math.pow(alice,y))%p;
        double alice1=(Math.pow(g,y))%p;
        double bob1=(Math.pow(bob,x))%p; 
        double s=(Math.pow(g,(x*y)))%p;
        System.out.println("shhhshushsdsh");
        System.out.println("jxhjs"+alice);
        System.out.println("jsj"+bob);
        System.out.println("jsj"+alice1);
        System.out.println("jnj"+bob1);
        System.out.println("sknkjs"+s);
        if(alice1==s && alice1==bob1){
            System.out.println("dhsududwud");
        }
        else{
            System.out.println("jsjhduhs");
        }
    }
}
