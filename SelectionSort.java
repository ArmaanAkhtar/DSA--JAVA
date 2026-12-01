public class SelectionSort
{
    // int
    public static int[] selection(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            int min = arr[i];
            int loc = i;
            for(int j=i+1;j<arr.length;j++)
            {
                if(min>arr[j])
                {
                    min = arr[j];
                    loc = j;
                }
            }
            if(loc!=i)
            {
                arr[loc] = arr[i];
                arr[i] = min;
            }
        }
        return arr;
    }

    // float
    public static float[] selection(float[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            float min = arr[i];
            int loc = i;
            for(int j=i+1;j<arr.length;j++)
            {
                if(min>arr[j])
                {
                    min = arr[j];
                    loc = j;
                }
            }
            if(loc!=i)
            {
                arr[loc] = arr[i];
                arr[i] = min;
            }
        }
        return arr;
    }

    // double
    public static double[] selection(double[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            double min = arr[i];
            int loc = i;
            for(int j=i+1;j<arr.length;j++)
            {
                if(min>arr[j])
                {
                    min = arr[j];
                    loc = j;
                }
            }
            if(loc!=i)
            {
                arr[loc] = arr[i];
                arr[i] = min;
            }
        }
        return arr;
    }

    // String
    public static String[] selection(String[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            String min = arr[i];
            int loc = i;
            for(int j=i+1;j<arr.length;j++)
            {
                if(compare(min,arr[j])>0)
                {
                    min = arr[j];
                    loc = j;
                }
            }
            if(loc!=i)
            {
                arr[loc] = arr[i];
                arr[i] = min;
            }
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
        String[] d = {"Yousuf","Hamza","armaan","Ali","ali","Armaan"};

        System.out.println("int");
        display(a);
        display(selection(a));

        System.out.println("float");
        display(b);
        display(selection(b));

        System.out.println("double");
        display(c);
        display(selection(c));

        System.out.println("String");
        display(d);
        display(selection(d));
    }
}
