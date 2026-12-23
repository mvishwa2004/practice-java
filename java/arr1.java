import java.util.stream.Stream;
public class arr1 {
    public static void main(String args[]){
        String[] names={"vishwa","sasi","raja","giri","shaul"};
        System.out.println("........example1..........");
        for(int i=0;i<names.length;i++){
            System.out.println(names[i]);
       }
       System.out.println("........example2..........");
       for(String arr:names){
        System.out.println(arr);
       }
       System.out.println(".........example3..........");
       Stream.of(names).forEach(name -> System.out.println(name));
       System.out.println("..........revese order...........");
       for(int i=names.length-1;i>=0;i--){
        System.out.println(names[i]);
       }
   }
}
