#include "UI.h"
#include <iostream>
#include "Person.h"
#include "Family.h"

using namespace std;

void UI::printMenu()
{
	cout << "1. Add human" << endl;
	cout << "2. Show all humans" << endl;
	cout << "3. Show all humans to receive citizenship" << endl;
	cout << "4. Save to file" << endl;
	cout << "0. Exit" << endl;
}

void UI::addHuman()
{
	cout << "Enter the type of human (1 for Person, 2 for Family): ";
	int type;
	cin >> type;
	switch (type)
	{
	case 1:
	{
		int USbirthday;
		bool american;
		cout << "Enter US birthday: ";
		cin >> USbirthday;
		cout << "Is the person American? (1 for yes, 0 for no): ";
		cin >> american;
		this->controller.addHuman(new Person(USbirthday, american));
		break;
	}
	case 2:
	{
		int membersNo;
		int americans;
		int USbirthday;
		cout << "Enter number of members: ";
		cin >> membersNo;
		cout << "Enter number of Americans: ";
		cin >> americans;
		cout << "Enter US birthday: ";
		cin >> USbirthday;
		this->controller.addHuman(new Family(membersNo, americans, USbirthday));
		break;
	}
	default:
		break;
	}
}

void UI::showAll()
{
	vector<Human*> humans = this->controller.getAll();
	for (auto human : humans)
	{
		cout << human->toString() << endl;
	}
}

void UI::add3Humans()
{
	this->controller.addHuman(new Person(10, true));
	this->controller.addHuman(new Person(5, false));
	this->controller.addHuman(new Family(3, 1, 10));
}

void UI::showAllToReceiveCitizenship()
{
	for (auto human : this->controller.getAllToReceiveCitizenship())
	{
		cout << human->toString() << endl;
	}
}

void UI::writeToFile()
{
	std::vector<Human*> humansToBeDeported = this->controller.getAllToBeDeported();
	std::vector<Human*> humansToReceiveCitizenship = this->controller.getAllToReceiveCitizenship();
	this->controller.writeToFile("humansToBeDeported.txt", humansToBeDeported);
	this->controller.writeToFile("humans.txt", humansToReceiveCitizenship);
}

void UI::run()
{
	int option;
	this->add3Humans();
	do {
		printMenu();
		cout << "Choose an option: ";
		cin >> option;
		switch (option)
		{
		case 1:
			this->addHuman();
			break;
		case 2:
			this->showAll();
			break;
		case 3:
			this->showAllToReceiveCitizenship();
			break;
		case 4:
			this->writeToFile();
			break;
		}

	} while (option != 0);
}
