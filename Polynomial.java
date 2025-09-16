public class Polynomial{

	double [] coefficients;
	
	public Polynomial(){
		coefficients = new double[]{0};	
	}
	
	public Polynomial(double[] coeff){
		coefficients = new double[coeff.length];
		for (int i=0; i<coeff.length; i++){
			coefficients[i] = coeff[i];
		}
		
	}
	
	public Polynomial add(Polynomial poly){
		
		int maxLength = Math.max(this.coefficients.length, poly.coefficients.length);
		double [] resultCoeffs = new double[maxLength];
		for (int i=0; i<maxLength; i++){
			double a = 0;
			double b = 0;
			if (i<this.coefficients.length){
				a = this.coefficients[i];
			}
			if (i<poly.coefficients.length){
				b = poly.coefficients[i];
			}
			
			resultCoeffs[i] = a + b;
		}
		return new Polynomial(resultCoeffs);
	}
	
	public double evaluate(double value){
		double result = 0;
		for (int i=0; i<coefficients.length; i++){
			result = result + coefficients[i]*(Math.pow(value,i));
		
		}
		return result;
	}

	public boolean hasRoot(double value){
		if (evaluate(value) == 0){
			return true;
		}
		return false;
	}
}
