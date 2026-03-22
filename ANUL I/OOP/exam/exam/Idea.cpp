#include "Idea.h"

string Idea::getTitle()
{
    return title;
}

string Idea::getDescription()
{
    return description;
}

string Idea::getStatus()
{
    return status;
}

string Idea::getCreator()
{
    return creator;
}

int Idea::getDuration()
{
    return duration;
}

void Idea::setTitle(string newTitle)
{
    title = newTitle;
}

void Idea::setDescription(string newDesc)
{
    description = newDesc;
}

void Idea::setStatus(string newStatus)
{
    status = newStatus;
}

void Idea::setCreator(string newCreator)
{
    creator = newCreator;
}

void Idea::setDuration(int newDuration)
{
    duration = newDuration;
}

istream& operator>>(istream& is, Idea& i)
{
	string line;
	getline(is, line);
	if (line.empty())
		return is;
	string title;
	string description;
	string status;
	string creator;
	string durationStr;

	stringstream ss(line);
	getline(ss, title, ' ');
	getline(ss, description, ' ');
	getline(ss, status, ' ');
	getline(ss, creator, ' ');
	getline(ss, durationStr, ' ');

	int duration = stoi(durationStr);
	i.setTitle(title);
	i.setDescription(description);
	i.setStatus(status);
	i.setCreator(creator);
	i.setDuration(duration);
	return is;
}


ostream& operator<<(ostream& os, const Idea& i)
{
	os << i.title << " " << i.description << " " << i.status << " " << i.creator << " " << i.duration << " ";
	return os;
}
