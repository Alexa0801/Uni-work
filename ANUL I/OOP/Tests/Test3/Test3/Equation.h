#pragma once
#include <sstream>
class Equation {
public:
	double a;
	double b;
	double c;
public:
	Equation() : a(0), b(0), c(0) {}
	Equation(double a, double b, double c);

	double getA() const { return a; }
	double getB() const { return b; }
	double getC() const { return c; }

};
std::istream& operator>>(std::istream& is, Equation& equation);
