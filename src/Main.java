import java.util.Arrays;
public class Main {
    public static void main(String[] args) {

        Integer[] arr1 = {1, 2, 3};
        Integer[] arr2 = {4, 5, 6};
        Integer[] mergedIntegers =
                GenericArrayUtility.mergeArrays(arr1, arr2);
        System.out.println("Merged Integer Array: "
                + Arrays.toString(mergedIntegers));

        String[] str1 = {"apple", "banana"};
        String[] str2 = {"cherry", "date"};

        String[] mergedStrings =
                GenericArrayUtility.mergeArrays(str1, str2);
        System.out.println("Merged String Array: "
                + Arrays.toString(mergedStrings));
    }
}
