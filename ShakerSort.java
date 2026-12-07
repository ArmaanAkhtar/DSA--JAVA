public class ShakerSort
{
    // int
    public static int[] shaker(int[] arr)
    {
        int j;
        for(int i=0;i<arr.length/2;i++)
        {
            for(j=i;j<arr.length-i-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
            for(int k=j;k>i;k--)
            {
                if(arr[k]<arr[k-1])
                {
                    int temp = arr[k];
                    arr[k] = arr[k-1];
                    arr[k-1] = temp;
                }
            }
        }
        return arr;
    }

    // float
    public static float[] shaker(float[] arr)
    {
        int j;
        for(int i=0;i<arr.length/2;i++)
        {
            for(j=i;j<arr.length-i-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    float temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
            for(int k=j;k>i;k--)
            {
                if(arr[k]<arr[k-1])
                {
                    float temp = arr[k];
                    arr[k] = arr[k-1];
                    arr[k-1] = temp;
                }
            }
        }
        return arr;
    }

    // double
    public static double[] shaker(double[] arr)
    {
        int j;
        for(int i=0;i<arr.length/2;i++)
        {
            for(j=i;j<arr.length-i-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    double temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
            for(int k=j;k>i;k--)
            {
                if(arr[k]<arr[k-1])
                {
                    double temp = arr[k];
                    arr[k] = arr[k-1];
                    arr[k-1] = temp;
                }
            }
        }
        return arr;
    }

    // String
    public static String[] shaker(String[] arr)
    {
        int j;
        for(int i=0;i<arr.length/2;i++)
        {
            for(j=i;j<arr.length-i-1;j++)
            {
                if(compare(arr[j],arr[j+1])>0)
                {
                    String temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
            for(int k=j;k>i;k--)
            {
                if(compare(arr[k],arr[k-1])<0)
                {
                    String temp = arr[k];
                    arr[k] = arr[k-1];
                    arr[k-1] = temp;
                }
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
        String[] d = {"Mughal","armaan","Akhtar","Armaan","mughal","Ali"};

        System.out.println("int");
        display(a);
        display(shaker(a));

        System.out.println("float");
        display(b);
        display(shaker(b));

        System.out.println("double");
        display(c);
        display(shaker(c));

        System.out.println("String");
        display(d);
        display(shaker(d));
    }
}
