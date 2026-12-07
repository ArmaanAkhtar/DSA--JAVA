public class ShellSort
{
    // int
    public static int[] shell(int[] arr)
    {
        for(int i=arr.length/2;i>0;i=i/2)
        {
            for(int j=i;j<arr.length;j++)
            {
                for(int k=j-i;k>=0;k=k-i)
                {
                    if(arr[k+i]>=arr[k])
                    {
                        break;
                    }
                    else
                    {
                        int temp = arr[k];
                        arr[k] = arr[k+i];
                        arr[k+i] = temp;
                    }
                }
            }
        }
        return arr;
    }

    // float
    public static float[] shell(float[] arr)
    {
        for(int i=arr.length/2;i>0;i=i/2)
        {
            for(int j=i;j<arr.length;j++)
            {
                for(int k=j-i;k>=0;k=k-i)
                {
                    if(arr[k+i]>=arr[k])
                    {
                        break;
                    }
                    else
                    {
                        float temp = arr[k];
                        arr[k] = arr[k+i];
                        arr[k+i] = temp;
                    }
                }
            }
        }
        return arr;
    }

    // double
    public static double[] shell(double[] arr)
    {
        for(int i=arr.length/2;i>0;i=i/2)
        {
            for(int j=i;j<arr.length;j++)
            {
                for(int k=j-i;k>=0;k=k-i)
                {
                    if(arr[k+i]>=arr[k])
                    {
                        break;
                    }
                    else
                    {
                        double temp = arr[k];
                        arr[k] = arr[k+i];
                        arr[k+i] = temp;
                    }
                }
            }
        }
        return arr;
    }

    // String
    public static String[] shell(String[] arr)
    {
        for(int i=arr.length/2;i>0;i=i/2)
        {
            for(int j=i;j<arr.length;j++)
            {
                for(int k=j-i;k>=0;k=k-i)
                {
                    if(compare(arr[k+i],arr[k])>=0)
                    {
                        break;
                    }
                    else
                    {
                        String temp = arr[k];
                        arr[k] = arr[k+i];
                        arr[k+i] = temp;
                    }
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
        display(shell(a));

        System.out.println("float");
        display(b);
        display(shell(b));

        System.out.println("double");
        display(c);
        display(shell(c));

        System.out.println("String");
        display(d);
        display(shell(d));
    }
}
