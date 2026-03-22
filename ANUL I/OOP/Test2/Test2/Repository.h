#pragma once
#include "Human.h"

#include <vector>

class Repository {
private:
	std::vector<Human*> humans;
	std::string fileName;
public:
	Repository(std::string fileName);
	~Repository() {
		for (auto human : humans) {
			delete human;
		}
	}
	void addHuman(Human* human);
	std::vector<Human*> getAll();
	std::vector<Human*> getAllToReceiveCitizenship();
	std::vector<Human*> getAllToBeDeported();
	void writeToFile(std::string fileName, std::vector<Human*> humans);
};
