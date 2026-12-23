class c8{
    public static void main(String args[]){
        //Count Vowels in a String
        String name="educatio";
        int count=0;
        for(int i=0;i<name.length();i++){
            char ch=name.charAt(i);
            if("aeiouAEIOU".indexOf(ch)!=-1){
                count++;
            }

        }
        System.out.println(count);
    }
}