#include "Equation.h"

Equation::Equation(double a, double b, double c)
{
	this->a = a;
	this->b = b;
	this->c = c;
}

std::istream& operator>>(std::istream& is, Equation& equation) {
	std::string line;
	if (std::getline(is, line)) {
		std::istringstream iss(line);
		std::string token;

		std::getline(iss, token, ',');
		equation.a = std::stod(token);

		std::getline(iss, token, ',');
		equation.b = std::stod(token);

		std::getline(iss, token, ',');
		equation.c = std::stod(token);

	}
	return is;
}
