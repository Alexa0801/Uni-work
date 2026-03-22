#include "Researcher.h"

string Researcher::getName()
{
    return name;
}

string Researcher::getPosition()
{
    return position;
}

void Researcher::setName(string newName)
{
    name = newName;
}

void Researcher::setPosition(string newPosition)
{
    position = newPosition;
}

istream& operator>>(istream& is, Researcher& r)
{
    string line;
    getline(is, line);
    if (line.empty())
        return is;
    stringstream ss(line);
    string name;
    string position;
    getline(ss, name, ' ');
    getline(ss, position, ' ');
    r.name = name;
    r.position = position;
    return is;
}
