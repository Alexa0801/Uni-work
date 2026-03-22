#pragma once
#include"Human.h"

class Person : public Human
{
private:
	int USbirthday;
	bool american;
public:
	Person(int USbirthday, bool american);
	//~Person();
	bool receiveCitiezenship() override;
	bool mustBeDeported() override;
	std::string toString() override;
};