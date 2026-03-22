#pragma once
#include "Bill.h"
#include <fstream>
#include <vector>

class Repository
{
private:
	std::vector<Bill> bills;

	void loadFromFile();
public:
	Repository();
	std::vector<Bill> getAll() const;
};