#include "Repo.h"
#include <fstream>
#include <sstream>
#include <algorithm>
Repo::Repo(string userFile, string itemFIle)
{
	this->userFIle = userFile;
	this->itemFile = itemFIle;
	this->read();
}

Repo::~Repo()
{
	for (auto u : this->users)
		delete u;
	for (auto i : this->items)
		delete i;
}

vector<User*> Repo::getUsers()
{
	return this->users;
}

vector<Item*> Repo::getItems()
{
	return this->items;
}


void Repo::read()
{
	ifstream f(this->userFIle);
	while (true) {
		User* user = new User();
		if (f >> *user)
			this->users.push_back(user);
		else
		{
			delete user;
			break;
		}
	}
	f.close();

	ifstream g(this->itemFile);
	while (true) {
		Item* item = new Item();
		if (g >> *item) {
			this->items.push_back(item);
		}
		else {
			delete item;
			break;
		}
	}
	g.close();
}

void Repo::write()
{
	ofstream f(this->userFIle);
	for (auto u : this->users)
	{
		f << *u << endl;
	}
	f.close();
	ofstream g(this->itemFile);
	for (auto i : this->items)
	{
		g << *i << endl;
	}
	g.close();
}

void Repo::addItem(Item* item)
{
	this->items.push_back(item);
}
