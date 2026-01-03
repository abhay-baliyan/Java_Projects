import java.util.*;
public class Sorting_Visualizer{
    static Scanner sc = new Scanner(System.in);
    static void printarr(int[] arr){
        for(int val:arr){
            System.out.print(val+" ");
        }
        System.out.println();
    }
    public static int[] getarr(){
        System.out.print("Enter number of elements : ");
        int s=sc.nextInt();
        int[] arr=new int[s];
        for (int i = 0; i < s; i++) {
            System.out.print("Element "+(i+1)+" : ");
            arr[i]=sc.nextInt();
        }
        return arr;
    }
    public static int[] swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        return arr;
    }
    public static void bubble(int[] arr){
        int count=1;
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    System.out.print("Step - "+count+" : \t");
                    swap(arr,j,j+1);
                    printarr(arr);
                    count++;
                }
            }
        }
    }
    public static void selection(int[] arr){
        int count=1;
        for(int i=0;i<arr.length-1;i++){
            int min=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            if (min!=i){
                System.out.print("Step - " +count +" : \t");
                swap(arr,i,min);
                printarr(arr);
                count++;
            }
        }
    }
    public static void insertion(int[] arr) {
        int count = 1;
        for (int i=1;i<arr.length;i++) {
            int key=arr[i];
            int j=i-1;
            while (j>=0 && arr[j]>key) {
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
            System.out.println("Step - " + count + " : \t");
            printarr(arr);
            count++;
        }
    }
    static void quick(int[] arr,int low,int high){
        if (low<high){
            int p=partition(arr,low,high);
            System.out.print("After partition at index " + p + " : \t");
            printarr(arr);
            quick(arr,low,p-1);
            quick(arr,p+1,high);
        }
    }
    static int partition(int[] arr,int low,int high){
        int pivot=arr[high];
        int i=low-1;
        for (int j=low;j<high;j++){
            if (arr[j]<pivot){
                i++;
                swap(arr,i,j);
            }
        }
        swap(arr,i+1,high);
        return (i+1);
    }
    public static void mergeSort(int[] arr,int left,int right){
        if (left<right){
            int mid=(left+right)/2;
            mergeSort(arr,left,mid);
            mergeSort(arr,mid+1,right);
            merge(arr,left,mid,right);
            System.out.print("Merged ["+left+"–"+right+"] : \t");
            printarr(arr);
        }
    }
    public static void merge(int[] arr,int left,int mid,int right){
        int n1=mid-left+1;
        int n2=right-mid;
        int[] l=new int[n1];
        int[] r=new int[n2];
        for (int i=0;i<n1;++i)
            l[i]=arr[left+i];
        for (int j=0;j<n2;++j)
            r[j]=arr[mid+1+j];
        int i=0,j=0,k=left;
        while(i<n1 && j<n2){
            if (l[i]<=r[j]) {
                arr[k]=l[i];
                i++;
            } else{
                arr[k]=r[j];
                j++;
            }
            k++;
        }
        while(i<n1){
            arr[k]=l[i];
            i++;
            k++;
        }
        while(j<n2){
            arr[k]=r[j];
            j++;
            k++;
        }
    }
    public static int getchoice(){
        System.out.println("Enter your choice \n1. Bubble Sort\n2. Selection sort\n3. Insertion Sort\n4. Quick sort\n5. Merge sort");
        int choice=sc.nextInt();
        return choice;
    }
    public static void main(String []args){
        int []arr=getarr();
        int ch=getchoice();
        switch(ch){
            case 1:
                System.out.println("Bubble sort :- ");
                System.out.println("Orignal array : ");
                printarr(arr);
                bubble(arr);
                System.out.println("Final array : ");
                printarr(arr);
                break;
            case 2:
                System.out.println("Selection sort :- ");
                System.out.println("Orignal array : ");
                printarr(arr);
                selection(arr);
                System.out.println("Final array : ");
                printarr(arr);
                break;
            case 3:
                System.out.println("Insertion sort :- ");
                System.out.println("Orignal array : ");
                printarr(arr);
                insertion(arr);
                System.out.println("Final array : ");
                printarr(arr);
                break;
            case 4:
                System.out.println("Quick sort :- ");
                System.out.println("Orignal array : ");
                printarr(arr);
                quick(arr,0,arr.length-1);
                System.out.println("Final array : ");
                printarr(arr);
                break;
            case 5:
                System.out.println("Merge sort :- ");
                System.out.println("Orignal array : ");
                printarr(arr);
                mergeSort(arr,0,arr.length-1);
                System.out.println("Final array : ");
                printarr(arr);
                break;
            default:
                System.out.println("Invalid choice!");
                break;
        }
        sc.close();
    }
}