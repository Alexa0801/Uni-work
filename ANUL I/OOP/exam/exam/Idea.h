#pragma once
#include <string>
#include <fstream>
#include<sstream>

using namespace std;

class Idea {
private:
	string title;
	string description;
	string status;
	string creator;
	int duration;
public:
	Idea() {}
	Idea(string title, string description, string status, string creator, int duration) :title(title), description(description), status(status), creator(creator), duration(duration) {}
	
	string getTitle();
	string getDescription();
	string getStatus();
	string getCreator();
	int getDuration();

	void setTitle(string newTitle);
	void setDescription(string newDesc);
	void setStatus(string newStatus);
	void setCreator(string newCreator);
	void setDuration(int newDuration);

	friend istream& operator>>(istream& is, Idea& i);
	friend ostream& operator<<(ostream& os, const Idea& i);
};