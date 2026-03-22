#include "Repository.h"

void Repository::loadFromFile()
{
    std::ifstream inFile("equations.txt");
    if (!inFile.is_open()) {
        throw std::runtime_error("Could not open file");
    }

	Equation equation;
    while (inFile >> equation) {
        equations.push_back(equation);
    }
    inFile.close();
}

Repository::Repository()
{
	loadFromFile();
}

std::vector<Equation> Repository::getAll() const
{
    return equations;
}

void Repository::addEquation(const Equation& equation)
{
	equations.push_back(equation);
	std::ofstream outFile("equations.txt", std::ios::app);
	if (!outFile.is_open()) {
		throw std::runtime_error("Could not open file for writing");
	}
	outFile << equation.a << "," << equation.b << "," << equation.c << "\n";
	outFile.close();
}



