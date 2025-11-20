/* Quiick sort is a highlt unstable algorithm.
   it is recursive algorithm.
   it uses the idea of divide and conquer.
   it is a in-place algo.
 */

public class quickSort { 
    public static int partition(int arr[], int LB, int UB){
        int pivot=arr[LB];
        int up=UB+1;
        int down=LB;
        while(down<=up){
            do{
               down++;
            }while(arr[down]< pivot);
            do{
               up--;
            }while(arr[up]> pivot);

            if(down < up){
                int temp= arr[down];
                arr[down]=arr[up];
                arr[up]= temp;
            }
        }
        int temp=arr[LB];
        arr[LB]= arr[up];
        arr[up]=temp;

        return up;
    }   
    public static void Q_sort(int A[], int LB,int UB) {
        int u;
        if(LB<UB){
            u=partition(A, LB, UB);
            Q_sort(A, LB, u-1);
            Q_sort(A, u+1, UB);
        }    
    }
    public static void main(String[] args) {
        int arr[]={44,33,11,55,77,90,40,60,99,22,88,66};
        Q_sort(arr, 0,arr.length-1);
        System.out.println("sorted array");
        for(int i=0; i< arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }


}
    