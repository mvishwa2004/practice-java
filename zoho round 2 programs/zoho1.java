class zoho1{
    public static void main(String args[]){

        // Pangram Checking
        //String s="ABC def ghi jkl mnop qrstuvwxyz";
        System.out.println(check("ABCDEFghijklmnopqrstuvxwxyz"));
        System.out.println(check("abcdefghijmkljftt"));
    }        
        
       
    public static boolean check(String s){
       
         s=s.toLowerCase();
        boolean name=true;
        for(char ch='a';ch<='z';ch++){
            if(!s.contains(ch+"")){
                 name=false;
                break;
            }
        }
        return name;
    }
}

