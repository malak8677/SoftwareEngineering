public class PolynomeSecondDegre {
    public double[] calculateRoots(double a, double b, double c){
        double delta = b*b-4*a*c;
        if (delta>0){
            double x1=(-b- Math.sqrt(delta))/(2*a);
            double x2=(-b+ Math.sqrt(delta))/(2*a);

            return new double[]{x1,x2};
        }else if (delta==0){
            double x = -b/(2*a);
            return new double[]{x};
        }else{
            return new double[]{};
        }
    }
}
