class c11{
    public static void main(String args[]){
        String name="education";
        //Print All Consonants in a String
    
        for(int i=0;i<name.length();i++){
            char ch=name.charAt(i);
        if((ch>='a'&&ch<='z'||ch>='A'&&ch<='z')&&("aeiouAEIOU".indexOf(ch)==-1)){
            System.out.println(ch);
        }
        
        }
        
    }
}