public class QuickSort
{
    // int
    public static int partition(int[] a,int low,int high)
    {
        int pivot = a[high];
        int i = low-1;
        for(int j=low;j<high;j++)
        {
            if(a[j]<=pivot)
            {
                i++;
                int t = a[i];
                a[i] = a[j];
                a[j] = t;
            }
        }
        int t = a[i+1];
        a[i+1] = a[high];
        a[high] = t;
        return i+1;
    }

    public static void quickSort(int[] a,int low,int high)
    {
        if(low<high)
        {
            int p = partition(a,low,high);
            quickSort(a,low,p-1);
            quickSort(a,p+1,high);
        }
    }

    // float
    public static int partition(float[] a,int low,int high)
    {
        float pivot = a[high];
        int i = low-1;
        for(int j=low;j<high;j++)
        {
            if(a[j]<=pivot)
            {
                i++;
                float t = a[i];
                a[i] = a[j];
                a[j] = t;
            }
        }
        float t = a[i+1];
        a[i+1] = a[high];
        a[high] = t;
        return i+1;
    }

    public static void quickSort(float[] a,int low,int high)
    {
        if(low<high)
        {
            int p = partition(a,low,high);
            quickSort(a,low,p-1);
            quickSort(a,p+1,high);
        }
    }

    // double
    public static int partition(double[] a,int low,int high)
    {
        double pivot = a[high];
        int i = low-1;
        for(int j=low;j<high;j++)
        {
            if(a[j]<=pivot)
            {
                i++;
                double t = a[i];
                a[i] = a[j];
                a[j] = t;
            }
        }
        double t = a[i+1];
        a[i+1] = a[high];
        a[high] = t;
        return i+1;
    }

    public static void quickSort(double[] a,int low,int high)
    {
        if(low<high)
        {
            int p = partition(a,low,high);
            quickSort(a,low,p-1);
            quickSort(a,p+1,high);
        }
    }

    // String
    public static int partition(String[] a,int low,int high)
    {
        String pivot = a[high];
        int i = low-1;
        for(int j=low;j<high;j++)
        {
            if(compare(a[j],pivot)<=0)
            {
                i++;
                String t = a[i];
                a[i] = a[j];
                a[j] = t;
            }
        }
        String t = a[i+1];
        a[i+1] = a[high];
        a[high] = t;
        return i+1;
    }

    public static void quickSort(String[] a,int low,int high)
    {
        if(low<high)
        {
            int p = partition(a,low,high);
            quickSort(a,low,p-1);
            quickSort(a,p+1,high);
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
        quickSort(a,0,a.length-1);
        display(a);

        System.out.println("float");
        display(b);
        quickSort(b,0,b.length-1);
        display(b);

        System.out.println("double");
        display(c);
        quickSort(c,0,c.length-1);
        display(c);

        System.out.println("String");
        display(d);
        quickSort(d,0,d.length-1);
        display(d);
    }
}
