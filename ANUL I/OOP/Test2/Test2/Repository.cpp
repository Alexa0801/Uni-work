#include "Repository.h"
#include <iostream>
#include <fstream>
Repository::Repository(std::string fileName)
{
	this->fileName = fileName;

}

void Repository::addHuman(Human* human)
{
	this->humans.push_back(human);
}

std::vector<Human*> Repository::getAll()
{
	return this->humans;
}

std::vector<Human*> Repository::getAllToReceiveCitizenship()
{
	std::vector<Human*> toReceiveCitizenship;
	for (auto human : this->humans)
	{
		if (human->receiveCitiezenship())
		{
			toReceiveCitizenship.push_back(human);
		}
	}
	return toReceiveCitizenship;
}

std::vector<Human*> Repository::getAllToBeDeported()
{
	std::vector<Human*> toBeDeported;
	for (auto human : this->humans)
	{
		if (human->mustBeDeported())
		{
			toBeDeported.push_back(human);
		}
	}
	return toBeDeported;
}

void Repository::writeToFile(std::string fileName, std::vector<Human*> humans)
{
	std::ofstream file(fileName);
	if (file.is_open())
	{
		for (auto human : humans)
		{
			file << human->toString() << std::endl;
		}
		file.close();
	}
	else
	{
		std::cerr << "Unable to open file";
	}
}

