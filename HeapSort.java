public class HeapSort
{
    // int
    public static void heapify(int[] arr,int size,int i)
    {
        while(true)
        {
            int largest = i;
            int left = 2*i+1;
            int right = 2*i+2;
            if(left<size && arr[left]>arr[largest])
            {
                largest = left;
            }
            if(right<size && arr[right]>arr[largest])
            {
                largest = right;
            }
            if(largest==i)
            {
                break;
            }
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            i = largest;
        }
    }

    public static int[] heap(int[] arr)
    {
        // Marhala 1: build max heap
        for(int i=arr.length/2-1;i>=0;i--)
        {
            heapify(arr,arr.length,i);
        }
        // Marhala 2: root ko aakhir mein bhejo aur heapify karo
        for(int end=arr.length-1;end>0;end--)
        {
            int temp = arr[0];
            arr[0] = arr[end];
            arr[end] = temp;
            heapify(arr,end,0);
        }
        return arr;
    }

    // float
    public static void heapify(float[] arr,int size,int i)
    {
        while(true)
        {
            int largest = i;
            int left = 2*i+1;
            int right = 2*i+2;
            if(left<size && arr[left]>arr[largest])
            {
                largest = left;
            }
            if(right<size && arr[right]>arr[largest])
            {
                largest = right;
            }
            if(largest==i)
            {
                break;
            }
            float temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            i = largest;
        }
    }

    public static float[] heap(float[] arr)
    {
        // Marhala 1: build max heap
        for(int i=arr.length/2-1;i>=0;i--)
        {
            heapify(arr,arr.length,i);
        }
        // Marhala 2: root ko aakhir mein bhejo aur heapify karo
        for(int end=arr.length-1;end>0;end--)
        {
            float temp = arr[0];
            arr[0] = arr[end];
            arr[end] = temp;
            heapify(arr,end,0);
        }
        return arr;
    }

    // double
    public static void heapify(double[] arr,int size,int i)
    {
        while(true)
        {
            int largest = i;
            int left = 2*i+1;
            int right = 2*i+2;
            if(left<size && arr[left]>arr[largest])
            {
                largest = left;
            }
            if(right<size && arr[right]>arr[largest])
            {
                largest = right;
            }
            if(largest==i)
            {
                break;
            }
            double temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            i = largest;
        }
    }

    public static double[] heap(double[] arr)
    {
        // Marhala 1: build max heap
        for(int i=arr.length/2-1;i>=0;i--)
        {
            heapify(arr,arr.length,i);
        }
        // Marhala 2: root ko aakhir mein bhejo aur heapify karo
        for(int end=arr.length-1;end>0;end--)
        {
            double temp = arr[0];
            arr[0] = arr[end];
            arr[end] = temp;
            heapify(arr,end,0);
        }
        return arr;
    }

    // String
    public static void heapify(String[] arr,int size,int i)
    {
        while(true)
        {
            int largest = i;
            int left = 2*i+1;
            int right = 2*i+2;
            if(left<size && compare(arr[left],arr[largest])>0)
            {
                largest = left;
            }
            if(right<size && compare(arr[right],arr[largest])>0)
            {
                largest = right;
            }
            if(largest==i)
            {
                break;
            }
            String temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            i = largest;
        }
    }

    public static String[] heap(String[] arr)
    {
        // Marhala 1: build max heap
        for(int i=arr.length/2-1;i>=0;i--)
        {
            heapify(arr,arr.length,i);
        }
        // Marhala 2: root ko aakhir mein bhejo aur heapify karo
        for(int end=arr.length-1;end>0;end--)
        {
            String temp = arr[0];
            arr[0] = arr[end];
            arr[end] = temp;
            heapify(arr,end,0);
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
        display(heap(a));

        System.out.println("float");
        display(b);
        display(heap(b));

        System.out.println("double");
        display(c);
        display(heap(c));

        System.out.println("String");
        display(d);
        display(heap(d));
    }
}
