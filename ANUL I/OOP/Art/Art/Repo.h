#pragma once
#include <vector>
#include "User.h"
#include "Item.h"
#include<string>

using namespace std;

class Repo {
private:
	vector<User*> users;
	vector<Item*> items;
	string userFIle;
	string itemFile;
public:
	Repo(string userFile, string itemFIle);
	~Repo();
	vector<User*> getUsers();
	vector<Item*> getItems();
	void read();
	void write();
	void addItem(Item* item);
};