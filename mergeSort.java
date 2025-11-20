public class mergeSort {
    public static void merge(int A[], int l, int m, int n){
        int R[]=new int [50];
        int i,j,k;
        i=l;
        j=m+1;
        k=l;
        while(i<=m && j<=n){
            if(A[i]<= A[j]){
                R[k]=A[i];
                i++;
                k++;
            }else{
                R[k]=A[j];
                j++;
                k++;
            }
        }
        while(i<=m){
            R[k]=A[i];
            i++;
            k++;
        }
        while(j<=n){
            R[k]=A[j];
            j++;
            k++;
        }
        for(i=l; i<=n; i++){
            A[i]=R[i];
        }
    }
    public static void M_sort(int A[],int left ,int right) {
        int mid;
        if(left<right){
            mid=(left+right)/2;
            M_sort(A, left, mid);
            M_sort(A, mid+1, right);
            merge(A, left, mid, right);
        }
    }
    public static void main(String[] args) {
        int A[] = {38, 27, 43, 3, 9, 82, 10};

        System.out.println("Original Array:");
        for(int num : A){
            System.out.print(num + " ");
        }

        // Call merge sort
        M_sort(A, 0, A.length - 1);

        System.out.println("\n\nSorted Array:");
        for(int num : A){
            System.out.print(num + " ");
        }
    }
}
