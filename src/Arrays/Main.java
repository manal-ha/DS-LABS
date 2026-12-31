package Arrays;

public class Main {
    public static void main(String[] args) {

        Arrays arr= new Arrays();

        int []numbers= new int[5];
        int []a={24,3,92,12,9,7,8,25};

        int result= arr.linearSearch(a,12);
        if(result!=-1) {
            System.out.println("------------linearSearch------------");
            System.out.println("value found at index:" + result);
        }else{
        System.out.println("------------linearSearch------------");

        System.out.println("value not found");}


        System.out.println("------------shift_left_delete a------------");
        arr.shift_left_delete(a,1);
//        arr.shift_left_delete(a,1);


        System.out.println("------------sort a------------");
        java.util.Arrays.sort(a);
        arr.traversal(a);

        int resultb= arr.binarySearch(a,13,0,a.length-1);
        if(resultb!=-1){
        System.out.println("------------binarySearch------------");
        System.out.println("value found at index:"+resultb);}
        else{
        System.out.println("------------binarySearch------------");
        System.out.println("value not found");}


        System.out.println("------------delete------------");
         arr.delete(a,2);

        System.out.println("------------traversal a------------");
         arr.traversal(a);

        System.out.println("------------input------------");
        int []a2= new int[4];
        arr.input(a2);

        System.out.println("------------reverse_traversal a2------------");
        arr.reverse_traversal(a2);

        System.out.println("------------traversal using for each a------------");
        arr.traversal2(a);

        System.out.println("------------reverse_traversal a------------");
        arr.reverse_traversal(a);

        System.out.println("------------print numbers array------------");
        System.out.println(java.util.Arrays.toString(numbers));

    }
}
