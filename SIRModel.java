import java.io.*;
class SIRModel
{
    public static void main(String args[])
    {
        double h = .01;
        double t,s,i,r,b,g,N;
        N = doubleInput("Enter population");
        i = doubleInput("Enter number of people initially infected");
        s = N-i;
        r = 0;
        b = doubleInput("Enter transmission rate");
        g = doubleInput("Enter recovery rate");
        t = doubleInput("Enter number of days you want to simulate");
        double iterations = t/h;
        
        double olds,oldi,oldr;
        double imax = -1,tmax = -1;
        for(int j =0; j<=iterations;j++)
        {
            olds = s;
            oldi = i;
            oldr = r;
            s = olds -h*b*olds*oldi/N;
            i = oldi + h*((b*olds*oldi/N) - g*oldi);
            if(i<oldi)
            {
                imax = oldi;
                tmax = (j-1)*h;
                break;
            }
            r = oldr + h*g*oldi;
        }
        System.out.println("infection peak: "+imax+"people on day "+tmax);
    }
    
    
    static String getInput(String s) 
    {
        String input = null;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        if(s!=null&&s.length()>0)
        {
            System.out.print(s+" :: ");
        }
        else
        {
            System.out.print("Enter a string :: ");
        }
        boolean check = false;
        while(check == false)
        {
            try
            {
                input = br.readLine();
                check = true;
            }
            catch(IOException e)
            {
                System.out.println("Unable to read input");
            }
        }
        return input;
    }
    
    static double doubleInput(String s)
    {
        double input = 0;
        boolean check = false;
        while(check == false)
        {
           try
            {
                input = Double.parseDouble(getInput(s));
                check = true;
            }
            catch(NumberFormatException e)
            {
                System.out.println("Not a Number");
            } 
        }
        return input;
    }
}