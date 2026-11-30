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

        final int ref[]={1,2,3,4,5};
        get(arr);

    }
}