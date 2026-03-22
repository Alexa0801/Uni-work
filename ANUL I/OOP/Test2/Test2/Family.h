#pragma once
#include "Human.h"
#include <string>

class Family : public Human {
private:
	int USbirthday;
	int membersNo;
	int americans;

public:
	Family(int membersNo, int americans, int USbirthday);
	//~Family();
	bool receiveCitiezenship() override;
	bool mustBeDeported() override;
	std::string toString() override;
};