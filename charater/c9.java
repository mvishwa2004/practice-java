class c9{
    public static void main(String args[]){
        //count the consonets
        String name="education";
        int count =0;
        for(int i=0;i<name.length();i++){
            int ch=name.charAt(i);
        if((ch>='a'&&ch<='z'||ch>='A'&&ch<='z')&&("aeiouAEIOU".indexOf(ch)==-1)){
            count++;
        }
        
        }
        System.out.println(count);

    }
    

}