import java.util.Arrays;
public class main {

    public static int[] bubblesort(int[] arr){

        int n = arr.length;
        
        for(int i=0 ; i<n-1 ; i++){
             boolean isSwapped = false;
        for(int j=0 ; j<n-1-i ; j++ ){
            if(arr[j] > arr[j+1]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;

                isSwapped = true;
            }
        }  
        
        if(!isSwapped) break;
        }
        return arr;
    }
    
    public static void main(String[] args) {
        int[] arr = {5,1,2,4,3};


        System.out.println(Arrays.toString(bubblesort(arr)));
    }
}
