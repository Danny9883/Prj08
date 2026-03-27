package ex02;

import java.util.Scanner;

interface Ipo {
	void input();
	void process();
	void output();
}

class People {
	// Field
	private    int num;
	private String name;
	private    int year;
	private double pay;
	private    int partNum;
	private double bonus;
	private String partName;
	private double realMoney;
	
	// Constructor
	public People(int num, String name, int year, double pay, int partNum) {
		this.num = num;
		this.name = name;
		this.year = year;
		this.pay = pay;
		this.partNum = partNum;
	}

	// toString
	@Override
	public String toString() {
		return "People [num=" + num + ", name=" + name + ", year=" + year + ", pay=" + pay + ", partNum=" + partNum
				+ ", bonus=" + bonus + ", partName=" + partName + "]";
	}

	// Getter / Setter
	public int getNum() {
		return num;
	}
	public void setNum(int num) {
		this.num = num;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public double getPay() {
		return pay;
	}
	public void setPay(double pay) {
		this.pay = pay;
	}
	public int getPartNum() {
		return partNum;
	}
	public void setPartNum(int partNum) {
		this.partNum = partNum;
	}
	public double getBonus() {
		return bonus;
	}
	public void setBonus(double bonus) {
		this.bonus = bonus;
	}
	public String getPartName() {
		return partName;
	}
	public void setPartName(String partName) {
		this.partName = partName;
	}
	public double getRealMoney() {
		return realMoney;
	}
	public void setRealMoney(double realMoney) {
		this.realMoney = realMoney;
	}
	

	
	
}




class Product implements Ipo {
	
	private People p;

	@Override
	public void input() {
		Scanner  in  = new Scanner(System.in);
		System.out.println("입력 : 사번,이름,입사일,월급,부서번호");
		String  line = in.nextLine();
		String [] li = line.trim().split(",");
		int num      = Integer.parseInt(li[0].trim());
		String name  = li[1].trim();
		int year     = Integer.parseInt(li[2].trim());
		double pay   = Double.parseDouble(li[3].trim());
		int partNum  = Integer.parseInt(li[4].trim());
		
		p = new People(num, name, year, pay, partNum);
		
		
		
	}

	@Override
	public void process() {
		int years    = 2026-(p.getYear()/10000);
		double money = p.getPay();
		double bonus =  (money*0.005)*years;
		p.setBonus(bonus);
		p.setRealMoney(money+bonus);
		int partnum     = p.getPartNum();
		String partname = "";
		switch  (partnum) {
		case 10: partname = "인사"; break;
		case 20: partname = "자재"; break;
		case 30: partname = "총무"; break;
		case 40: partname = "연구개발"; break;
		case 50: partname = "생산"; break;
		case 60: partname = "서비스"; break;
		}
		p.setPartName(partname);
		
	}

	@Override
	public void output() {
		String  title = "사번  이름   입사일    월급  보너스  수령액  부서명";
		String   fmt  = " %s  %s  %d  %.2f  %.2f  %.2f  %s     \n";
		System.out.println(title);
		System.out.printf(fmt,p.getNum(),p.getName(),p.getYear(),p.getPay(),p.getBonus(),p.getRealMoney(),p.getPartName());
	}
	
}






public class TestOffice {

	public static void main(String[] args) {
		Product  p1  = new Product();
		p1.input();
		p1.process();
		p1.output();
		
	}

}
