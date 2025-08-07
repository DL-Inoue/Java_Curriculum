package sample.test;

import java.util.Date;

// カプセル化されたクラス
public class Circle {
	
	private double r; // 半径
	private String color; // 色
	private double weight; // 線の太さ
	
	private String name ; // 円の名前
	private String createdBy; // 作成者 
	private Date createdAt; // 作成日時
	
	
	public Circle(double r, String color, double weight) {
		this.r = r;
		this.color = color;
		this.weight = weight;
		System.out.println("マルを書きました！");
	}

	public double getR() {
		return r;
	}
	
	public void setR(double r) {
		this.r = r;
	}
	
	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public double getArea() {
		double pi = Math.PI;
		double area = this.r * this.r * pi;
		return area;
	}
	
	public double getArea(int i) {
		double pi = Math.PI;
		double area = this.r * this.r * pi;
		return area * i;
	}


}
