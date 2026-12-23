class c12{
    public static void main(String args[]){
        //Check String Contains Vowel or Not
        String name="vishwa";
        boolean found=false;
        for(int i=0;i<name.length();i++){
            char ch=name.charAt(i);
            if("aieouAEIOU".indexOf(ch)!=-1){
                found=true;
                break;
            }
        }
        System.out.println(found?"contarins vowel":"no vowel");

        
    }
} 