public class Example01{
    /*
    public static void get(int A[]){
         // work
        A=new int[]{66,77,88,99,100};
    }
    */
     public static void get(final int A[]){
         // work
        A=new int[]{66,77,88,99,100};
    }

    public static void main(String[] args) {
       
        int arr[]={11,22,33,44,55};

        final int ref[]={1,2,3,4,5};  // ref is final we can not assign new array to ref
         ref[0]=11;  // that will modify record as 1 to 11 in ref array
        get(arr);

    }
}