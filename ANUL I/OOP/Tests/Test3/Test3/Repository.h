#pragma once
#include <vector>
#include "Equation.h"
#include <fstream>
class Repository {
private:
	void loadFromFile();
	std::vector<Equation> equations;

public:
	Repository();
	std::vector<Equation> getAll() const;
	void addEquation(const Equation& equation);
};