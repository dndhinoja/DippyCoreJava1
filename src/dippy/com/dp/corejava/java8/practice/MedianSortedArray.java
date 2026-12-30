package dippy.com.dp.corejava.java8.practice;

public class MedianSortedArray {
    public static void main(String[] args) {
        MedianSortedArray medianOfSortedArray = new MedianSortedArray();
        int[] a = {2,2,4,4};
        int[] b = {2,2,4,4};
        System.out.println(medianOfSortedArray.findMedianSortedArrays(a, b));
    }
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] mergedArray = new int[nums1.length + nums2.length];
        int tempLength = mergedArray.length;
        double median = 0;
        if(tempLength%2==0) {
            tempLength = (tempLength / 2);
        }
        else {
            tempLength = (tempLength / 2);
        }

        int j =0, k=0, i =0;
        while(i< nums1.length && j< nums2.length && k<=tempLength){
            if(nums1[i] < nums2[j])
                mergedArray[k++] = nums1[i++];
            else if(nums1[i] == nums2[j]){
                mergedArray[k++] = nums1[i++];
                mergedArray[k++] = nums2[j++];
            }
            else
                mergedArray[k++] = nums2[j++];

        }

        while (i< nums1.length && k<=tempLength){
            mergedArray[k++] = nums1[i++];
        }

        while (j< nums2.length && k<=tempLength){
            mergedArray[k++] = nums2[j++];
        }

        if(mergedArray.length%2==0 && tempLength!=0 && mergedArray.length!=0)
            median = (mergedArray[tempLength-1] + mergedArray[tempLength])/2.0;

        else if(mergedArray.length%2!=0 && tempLength!=0 && mergedArray.length!=0)
            median = mergedArray[tempLength];

        else if(tempLength==0 && mergedArray.length!=0){
            median = mergedArray[tempLength];
        }

        return median;
    }
}
