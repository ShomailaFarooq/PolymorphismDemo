package com.demo.beans;

public class Triangle extends Shape{
private float base,height,s1,s2;

public Triangle() {
	super();
}

public Triangle(String color, int dimenssion,float base, float height, float s1, float s2) {
	super(color, dimenssion);
	this.base = base;
	this.height = height;
	this.s1 = s1;
	this.s2 = s2;
}

public float getBase() {
	return base;
}

public void setBase(float base) {
	this.base = base;
}

public float getHeight() {
	return height;
}

public void setHeight(float height) {
	this.height = height;
}

public float getS1() {
	return s1;
}

public void setS1(float s1) {
	this.s1 = s1;
}

public float getS2() {
	return s2;
}

public void setS2(float s2) {
	this.s2 = s2;
}

// calculate area of Triangle
@Override
 public float calculateArea() {
	System.out.println(this.getColor());
	return 0.5f*this.base*this.height;
}

public float calculatePerimeter() {
	return this.base+this.s1+this.s2;
}
public void showTriangle() {
	System.out.println("in show triangle");
}

@Override
public String toString() {
	return super.toString()+"Triangle [base=" + base + ", height=" + height + ", s1=" + s1 + ", s2=" + s2 + "]";
}



}
