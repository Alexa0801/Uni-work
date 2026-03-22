#pragma once
class Obs {
public:
	virtual ~Obs() = default;
	virtual void update() = 0;
};