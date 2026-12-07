public class InsertionSort
{
    // int
    public static int[] insertion(int[] arr)
    {
        for(int i=1;i<arr.length;i++)
        {
            int value = arr[i];
            int j = i-1;
            while(j>=0 && value<arr[j])
            {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = value;
        }
        return arr;
    }

    // float
    public static float[] insertion(float[] arr)
    {
        for(int i=1;i<arr.length;i++)
        {
            float value = arr[i];
            int j = i-1;
            while(j>=0 && value<arr[j])
            {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = value;
        }
        return arr;
    }

    // double
    public static double[] insertion(double[] arr)
    {
        for(int i=1;i<arr.length;i++)
        {
            double value = arr[i];
            int j = i-1;
            while(j>=0 && value<arr[j])
            {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = value;
        }
        return arr;
    }

    // String
    public static String[] insertion(String[] arr)
    {
        for(int i=1;i<arr.length;i++)
        {
            String value = arr[i];
            int j = i-1;
            while(j>=0 && compare(value,arr[j])<0)
            {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = value;
        }
        return arr;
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
        int[] a = {6,5,3,1,8,7,2,4};
        float[] b = {5.5f,2.3f,9.1f,1.7f,4.4f};
        double[] c = {10.25,3.5,8.75,1.125,6.0};
        String[] d = {"Mughal","armaan","Akhtar","Armaan","mughal","Ali"};

        System.out.println("int");
        display(a);
        display(insertion(a));

        System.out.println("float");
        display(b);
        display(insertion(b));

        System.out.println("double");
        display(c);
        display(insertion(c));

        System.out.println("String");
        display(d);
        display(insertion(d));
    }
}
