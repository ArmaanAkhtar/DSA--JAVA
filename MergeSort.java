public class MergeSort
{
    // int
    public static void sort(int[] arr)
    {
        if(arr.length<2)
        {
            return;
        }
        int middle = arr.length/2;
        int[] left = new int[middle];
        for(int i=0;i<middle;i++)
        {
            left[i] = arr[i];
        }
        int[] right = new int[arr.length-middle];
        for(int i=middle;i<arr.length;i++)
        {
            right[i-middle] = arr[i];
        }
        sort(left);
        sort(right);
        marge(left,right,arr);
    }

    public static void marge(int[] left,int[] right,int[] result)
    {
        int i=0,j=0,k=0;
        while(i<left.length && j<right.length)
        {
            if(left[i]<=right[j])
            {
                result[k++] = left[i++];
            }
            else
            {
                result[k++] = right[j++];
            }
        }
        while(i<left.length)
        {
            result[k++] = left[i++];
        }
        while(j<right.length)
        {
            result[k++] = right[j++];
        }
    }

    // float
    public static void sort(float[] arr)
    {
        if(arr.length<2)
        {
            return;
        }
        int middle = arr.length/2;
        float[] left = new float[middle];
        for(int i=0;i<middle;i++)
        {
            left[i] = arr[i];
        }
        float[] right = new float[arr.length-middle];
        for(int i=middle;i<arr.length;i++)
        {
            right[i-middle] = arr[i];
        }
        sort(left);
        sort(right);
        marge(left,right,arr);
    }

    public static void marge(float[] left,float[] right,float[] result)
    {
        int i=0,j=0,k=0;
        while(i<left.length && j<right.length)
        {
            if(left[i]<=right[j])
            {
                result[k++] = left[i++];
            }
            else
            {
                result[k++] = right[j++];
            }
        }
        while(i<left.length)
        {
            result[k++] = left[i++];
        }
        while(j<right.length)
        {
            result[k++] = right[j++];
        }
    }

    // double
    public static void sort(double[] arr)
    {
        if(arr.length<2)
        {
            return;
        }
        int middle = arr.length/2;
        double[] left = new double[middle];
        for(int i=0;i<middle;i++)
        {
            left[i] = arr[i];
        }
        double[] right = new double[arr.length-middle];
        for(int i=middle;i<arr.length;i++)
        {
            right[i-middle] = arr[i];
        }
        sort(left);
        sort(right);
        marge(left,right,arr);
    }

    public static void marge(double[] left,double[] right,double[] result)
    {
        int i=0,j=0,k=0;
        while(i<left.length && j<right.length)
        {
            if(left[i]<=right[j])
            {
                result[k++] = left[i++];
            }
            else
            {
                result[k++] = right[j++];
            }
        }
        while(i<left.length)
        {
            result[k++] = left[i++];
        }
        while(j<right.length)
        {
            result[k++] = right[j++];
        }
    }

    // String
    public static void sort(String[] arr)
    {
        if(arr.length<2)
        {
            return;
        }
        int middle = arr.length/2;
        String[] left = new String[middle];
        for(int i=0;i<middle;i++)
        {
            left[i] = arr[i];
        }
        String[] right = new String[arr.length-middle];
        for(int i=middle;i<arr.length;i++)
        {
            right[i-middle] = arr[i];
        }
        sort(left);
        sort(right);
        marge(left,right,arr);
    }

    public static void marge(String[] left,String[] right,String[] result)
    {
        int i=0,j=0,k=0;
        while(i<left.length && j<right.length)
        {
            if(compare(left[i],right[j])<=0)
            {
                result[k++] = left[i++];
            }
            else
            {
                result[k++] = right[j++];
            }
        }
        while(i<left.length)
        {
            result[k++] = left[i++];
        }
        while(j<right.length)
        {
            result[k++] = right[j++];
        }
    }

    public static int compare(String str1,String str2)
    {
        int k = 0;
        while(k<str1.length() && k<str2.length())
        {
            char a = Tolower(str1.charAt(k));
            char b = Tolower(str2.charAt(k));
            if(a!=b)
            {
                return a-b;
            }
            k++;
        }
        return str1.length()-str2.length();
    }

    public static char Tolower(char value)
    {
        if(value>=65 && value<=90)
        {
            return (char)(value+32);
        }
        return value;
    }

    public static void display(int[] arr)
    {
        for(int a : arr)
        {
            System.out.print(" "+a);
        }
        System.out.println();
    }

    public static void display(float[] arr)
    {
        for(float a : arr)
        {
            System.out.print(" "+a);
        }
        System.out.println();
    }

    public static void display(double[] arr)
    {
        for(double a : arr)
        {
            System.out.print(" "+a);
        }
        System.out.println();
    }

    public static void display(String[] arr)
    {
        for(String a : arr)
        {
            System.out.print(" "+a);
        }
        System.out.println();
    }

    public static void main(String[] args)
    {
        int[] a = {40,20,60,10,50,30};
        float[] b = {5.5f,2.3f,9.1f,1.7f,4.4f};
        double[] c = {10.25,3.5,8.75,1.125,6.0};
        String[] d = {"Mughal","armaan","Akhtar","Armaan","mughal","Ali"};

        System.out.println("int");
        display(a);
        sort(a);
        display(a);

        System.out.println("float");
        display(b);
        sort(b);
        display(b);

        System.out.println("double");
        display(c);
        sort(c);
        display(c);

        System.out.println("String");
        display(d);
        sort(d);
        display(d);
    }
}
