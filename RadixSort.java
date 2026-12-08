public class RadixSort
{
    // sab se bara number dhoondo
    public static int getMax(int[] arr)
    {
        int max = arr[0];
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max = arr[i];
            }
        }
        return max;
    }

    // ek digit (exp) ke hisaab se ek pass
    public static void countSort(int[] arr,int exp)
    {
        int[] output = new int[arr.length];
        int[] count = new int[10];

        // Qadam 1: gino
        for(int i=0;i<arr.length;i++)
        {
            count[(arr[i]/exp)%10]++;
        }

        // Qadam 2: cumulative count
        for(int i=1;i<10;i++)
        {
            count[i] = count[i] + count[i-1];
        }

        // Qadam 3: peeche se output banao
        for(int i=arr.length-1;i>=0;i--)
        {
            output[count[(arr[i]/exp)%10]-1] = arr[i];
            count[(arr[i]/exp)%10]--;
        }

        // Qadam 4: wapas copy karo
        for(int i=0;i<arr.length;i++)
        {
            arr[i] = output[i];
        }
    }

    // int
    public static int[] radix(int[] arr)
    {
        int max = getMax(arr);
        for(int exp=1;max/exp>0;exp=exp*10)
        {
            countSort(arr,exp);
        }
        return arr;
    }

    public static void display(int[] arr)
    {
        for(int a : arr)
        {
            System.out.print(" "+a);
        }
        System.out.println();
    }

    public static void main(String[] args)
    {
        int[] a = {170,45,75,90,802,24,2,66};
        int[] b = {329,457,657,839,436,720,355};

        System.out.println("int");
        display(a);
        display(radix(a));
        display(b);
        display(radix(b));
    }
}
