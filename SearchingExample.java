class SearchingExample{
    public static int linearSearch(int[] arr, int target){
        int i,index=-1;
        boolean got=false;
        for(i=0;i<arr.length;i++){
            if(arr[i]==target){
                index=i;
                got = true;
            }
        }
        if(got==true){
            return index;
        }
        else{
            return -1;
        }
    }
    public static void main(String args[])
    {
        int[] arr={5,10,6,2,4,67,89};
        int target=55;
        System.out.println(linearSearch(arr,target));
    }
}