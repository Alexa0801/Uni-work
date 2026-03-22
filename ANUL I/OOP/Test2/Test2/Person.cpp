#include "Person.h"

Person::Person(int USbirthday, bool american)
{
	this->USbirthday = USbirthday;
	this->american = american;
}

bool Person::receiveCitiezenship()
{
	if (this->american == true && USbirthday >= 10)
	{
		return true;
	}
	else
	{
		return false;
	}
}

bool Person::mustBeDeported()
{
	if (USbirthday <= 5)
	{
		return true;
	}
	else
	{
		return false;
	}
}

std::string Person::toString()
{
	return "Person: USbirthday: " + std::to_string(this->USbirthday) + ", " + "American: " + std::to_string(this->american);
}
