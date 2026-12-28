package com.PlacementAdda.day02;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Scanner;


class EmiCalculator1{
	private static final BigDecimal ZERO = BigDecimal.ZERO;
	private static final BigDecimal ONE = BigDecimal.ONE;
	private static final BigDecimal DIVISOR = new BigDecimal("1200");
	private static final RoundingMode ROUNDING = RoundingMode.HALF_EVEN;
	private static final MathContext MC = MathContext.DECIMAL128;


	public static BigDecimal calculateEmi( BigDecimal principal,BigDecimal annualRatePct , int months)
	{	 if(principal == null){
		throw new IllegalArgumentException("Please provide a principal principal cannot be null");
		}

		if(principal.compareTo(ZERO) <= 0){
		 throw new IllegalArgumentException("provide a principal is a !0");
		}

		if(annualRatePct == null){
			throw new IllegalArgumentException("Interest cannot be null provide a Interest");
		}

		if (annualRatePct.compareTo(ZERO) <=0){
			throw new IllegalArgumentException("Interest rate must be greater than zero ");
		}

		if(months <= 0){
			throw new IllegalArgumentException("Months must be greater than zero");
		}
	
		BigDecimal r = annualRatePct.divide(DIVISOR ,16,ROUNDING);

		BigDecimal onePlusR =ONE.add(r,MC);

		BigDecimal power = onePlusR.pow(months,MC);

		BigDecimal numerator = principal.multiply(r,MC).multiply(power,MC);

		BigDecimal denominator = power.subtract(ONE,MC);

		return numerator.divide(denominator,2,ROUNDING);
	}

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Loan Principal: ");
		BigDecimal principal =sc.nextBigDecimal();

		 System.out.print("Enter Annual Interest Rate: ");
		BigDecimal annualRatePct =sc.nextBigDecimal();

		 System.out.print("Enter Loan Tenure (Months): ");
		 var months = sc.nextInt();
	 
		BigDecimal emi = calculateEmi(
        	principal,
       		annualRatePct,
        	months
		);
		BigDecimal totalPayment = emi.multiply(BigDecimal.valueOf(months));

		BigDecimal totalInterest =totalPayment.subtract(principal).setScale(2,ROUNDING);

		System.out.println("===============================================");
		System.out.println(" PLACEMENT ADDA - LOAN EMI SUMMARY (HALF_EVEN)");
		System.out.println("===============================================");
		 System.out.printf("Loan Principal  : Rs %,12.2f%n",principal);
		 System.out.printf("Annual Interest :  %12.2f%%%n",annualRatePct);
		 System.out.printf("Tenure          :  %12dmonths%n",months);
		System.out.println("-----------------------------------------------");
		 System.out.printf("Monthly EMI     : Rs%,12.2f%n",emi);
		 System.out.printf("Total Payable   : Rs%,15.2f%n",totalPayment);
		 System.out.printf("Total Interest  : Rs%,15.2f%n",totalInterest);
		System.out.println("==============================================="); 
		}



}