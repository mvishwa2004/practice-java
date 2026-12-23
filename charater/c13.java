class c13{
    public static void main(String args[]){
        //Count Vowels and Consonants Separately
        String name="shabtha rishi";
        int count=0;
        int count1=0;
    
        for(int i=0;i<name.length();i++){
            char ch=name.charAt(i);
            if(Character.isLetter(ch)){
                 if(("aeiouAEIOU".indexOf(ch)!=-1)){
                count++;
                
            }
            else{
                count1++;
            }
            }
           
        }
        System.out.println(count);
        System.out.println(count1);
    }
}