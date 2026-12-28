public class FindDuplicate{
    public static void main(String[] args){

        int[] arr = {23,45,68,15,34,45};

        System.out.println("Duplicate Elements in the Array:");

        for(int i = 0 ; i < arr.length; i++){
            for(int j = i+1; j < arr.length; j++){
                if(arr[i] == arr[j]){
                    System.out.println(arr[i]+ " ");
                    break;
                }
            }
        }


    }
} 
