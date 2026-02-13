//public class secondLargest {
//    public static void main(String[] args) {
//        int[] arr = {2, 5, 6, 4, 34, 3, 90, 4, 5, 33};
//        int temp;
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i + 1; j < arr.length; j++) {
//                if (arr[i] < arr[j]) {  //just change sign for the second smallest element in java
//                    temp = arr[i];
//                    arr[i] = arr[j];
//                    arr[j] = temp;
//                }
//            }
//        }
//        for (int i=0;i<arr.length;i++){
//            System.out.print(arr[i]+" ");
//        }
//        System.out.println("2nd Largest number is:"+arr[1]);
//    }
//}






public class secondLargest {
    public static void main(String[] args) {

        int[] a={3,4,6,90,34,3,2,12};
        int temp;
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                if(a[i]<a[j]){
                    temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }

        }
        for (int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
       }
        System.out.println("The second largest is " + a[1]);

    }
}
















