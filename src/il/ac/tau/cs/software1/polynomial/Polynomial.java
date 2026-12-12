package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	
	private double[] polynom;

	public Polynomial() {
		polynom = new double[] {0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	
	public Polynomial(double[] coefficients) {
		polynom = new double[coefficients.length];
		for( int i=0 ; i < coefficients.length ; i ++) {
			polynom[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for(int deg = this.polynom.length - 1; deg > 0; deg--) {
			if(this.polynom[deg] != 0) {
				return deg;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if( n < this.polynom.length) {
		if( this.polynom[n] != 0) {
			return this.polynom[n];
		}
	}
		return 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if(this.polynom.length <= n) {
			double[] temp = new double[n+1];
			for( int i=0 ; i < this.polynom.length ; i++) {
				temp[i] = this.polynom[i];
			}
			temp[n] = c;
			this.polynom = temp;
		}
			
		else {
			this.polynom[n] = c;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int high = (polynomial.getDegree() > this.getDegree()) ? polynomial.getDegree() : this.getDegree();
		Polynomial res = new Polynomial();
		for(int i = 0 ; i <= high ; i++) {
			res.setCoefficient(i, this.getCoefficient(i) + polynomial.getCoefficient(i));
		}
		return res;

	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if(a == 0){
			return new Polynomial();
		}

		Polynomial res = new Polynomial();
		res.setCoefficient(this.getDegree(), this.getCoefficient(getDegree()) * a);
		for(int i =0 ; i < this.getDegree() ; i++) {
			res.setCoefficient(i, this.getCoefficient(i) * a);
			}
		return res;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double res = 0;
		for(int i = 0 ; i <= this.getDegree() ; i++) {
			res += this.getCoefficient(i) * Math.pow(x, i);
		}
		return res;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if( this.getDegree() == 0) {
			return new Polynomial();
		}

		Polynomial der = new Polynomial();
		der.setCoefficient(this.getDegree() - 1, 0);
		for( int i = 0; i < this.getDegree() ; i ++) {
			der.setCoefficient(i, this.getCoefficient(i+1) * (i + 1));
		}
		return der;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial dev_1 = this.getFirstDerivation();
		Polynomial dev_2 = dev_1.getFirstDerivation();

		double first = dev_1.computePolynomial(x);
		double second = dev_2.computePolynomial(x);

		return (first == 0 && second != 0);
	}
}
