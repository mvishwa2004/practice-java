//Check Uppercase or Lowercase
class c2{
    public static void main(String args[]){
        char ch='A';
        if(ch>='a'&&ch<='z'){
            System.out.println("lowercase");
            
        }

        if(ch>='A'&&ch<='Z'){
            System.out.println("uppercase");
        }
        else{
            System.out.println("not a element");
        }

    }
}