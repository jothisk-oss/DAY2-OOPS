package encapsulation;

public class ReportCard {
	private int roolNo;
	private String name;
	private int m1;
	private int m2;
	private int m3;
	private int m4;
	private int m5;
	private int total;
	private double avg;
	private String grade;
	
	public ReportCard(int roolNo, String name, int m1, int m2, int m3, int m4, int m5) {
		this.roolNo = roolNo;
		this.name = name;
		this.m1 = m1;
		this.m2 = m2;
		this.m3 = m3;
		this.m4 = m4;
		this.m5 = m5;
	}
	public int getRoolNo() {
		return roolNo;
	}
	public void setRoolNo(int roolNo) {
		this.roolNo = roolNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getM1() {
		return m1;
	}
	public void setM1(int m1) {
		this.m1 = m1;
	}
	public int getM2() {
		return m2;
	}
	public void setM2(int m2) {
		this.m2 = m2;
	}
	public int getM3() {
		return m3;
	}
	public void setM3(int m3) {
		this.m3 = m3;
	}
	public int getM4() {
		return m4;
	}
	public void setM4(int m4) {
		this.m4 = m4;
	}
	public int getM5() {
		return m5;
	}
	public void setM5(int m5) {
		this.m5 = m5;
	}
	public int getTotal() {
		return total;
	}

	public double getAvg() {
		return avg;
	}
	
	public String getGrade() {
		return grade;
	}
	void calculator() {
		total = this.m1+this.m2+this.m3+this.m4+this.m5;
		avg = total/5.0;
		if(avg > 95.00) grade = "O";
		else if(avg > 85.00) grade = "A+";
		else if(avg > 75.00) grade = "A";
		else if(avg > 70.00) grade = "B+";
		else if(avg > 65.00) grade = "B";
		else if(avg > 50.00) grade = "C";
		else grade = "U";
	}
void get() {
		
		System.out.println(this.roolNo+"\n"+this.name+"\n"+this.m1+"\n"+this.m2+"\n"+this.m3+"\n"+this.m4+"\n"+this.m5+"\n"+this.total+"\n"+this.avg+"\n"+this.grade);
	}

	
}
