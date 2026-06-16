class StringExample{
    public static void main(String args[])
    {
        String name = "goutham";
        
        int len=name.length();
        int count =0;

        //for(int i = len-1;i>=0;i--)
        //{
        //System.out.print(name.charAt(i)+" ");
        //}
        for(int i=0;i<len;i++)
        {
            if(name.charAt(i)=='a' || name.charAt(i)=='e' || name.charAt(i)=='i' || name.charAt(i)=='o' || name.charAt(i)=='u')
            {
               count++;
            }
        }
        System.out.println("vowel count is:" +count);


    }
}