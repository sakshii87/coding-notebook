class ReverseArray{

    public static void main(String[] args){

        int[] arr = {34,67,90,234,762};
        System.out.println("Reversed Array: ");

        for(int i = arr.length - 1; i >= 0; i--){
            System.out.print(arr[i] + " ");
    
        }
    }
}