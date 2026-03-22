#pragma once
#include <string>
class Human {
private:
	int USbirthday;
public:
	Human() = default;
	//Human(int USbirthday) : USbirthday(USbirthday) {};
	virtual ~Human() = default;
	virtual bool receiveCitiezenship() = 0;
	virtual bool mustBeDeported() = 0;
	virtual std::string toString() = 0;
};