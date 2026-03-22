#include "Controller.h"

void Controller::addHuman(Human* human)
{
	this->repository.addHuman(human);
}

std::vector<Human*> Controller::getAll()
{
	return this->repository.getAll();
}

std::vector<Human*> Controller::getAllToReceiveCitizenship()
{
	return this->repository.getAllToReceiveCitizenship();
}

std::vector<Human*> Controller::getAllToBeDeported()
{
	return this->repository.getAllToBeDeported();
}

void Controller::writeToFile(std::string fileName, std::vector<Human*> humans)
{
	this->repository.writeToFile(fileName, humans);
}


