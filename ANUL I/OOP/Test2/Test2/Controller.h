#pragma once
#include "Repository.h"
#include <vector>

class Controller {
private:
	Repository repository;
public:
	Controller(Repository repository) : repository(repository) {}
	void addHuman(Human* human);
	std::vector<Human*> getAll();
	std::vector<Human*> getAllToReceiveCitizenship();
	std::vector<Human*> getAllToBeDeported();
	void writeToFile(std::string fileName, std::vector<Human*> humans);
};