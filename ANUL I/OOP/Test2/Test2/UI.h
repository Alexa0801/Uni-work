#pragma once

#include"Controller.h"

class UI {
private:
	Controller controller;
public:
	UI(Controller& controller) : controller(controller) {}
	void printMenu();
	void addHuman();
	void showAll();
	void add3Humans();
	void showAllToReceiveCitizenship();
	void writeToFile();
	void run();
};