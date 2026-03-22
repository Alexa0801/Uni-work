#include "Family.h"

Family::Family(int membersNo, int americans, int USbirthday)
{
	this->membersNo = membersNo;
	this->americans = americans;
	this->USbirthday = USbirthday;
}

bool Family::receiveCitiezenship()
{
	if (this->americans >= 1 && USbirthday >= 10)
	{
		return true;
	}
	else
	{
		return false;
	}
}

bool Family::mustBeDeported()
{
	if (this->americans == 0 && USbirthday <= 3)
	{
		return true;
	}
	else
	{
		return false;
	}
}

std::string Family::toString()
{
	return "Family: No of members: " + std::to_string(this->membersNo) + ", " + "Americans: " + std::to_string(this->americans) + ", USbirthday: " + std::to_string(this->USbirthday);
}

