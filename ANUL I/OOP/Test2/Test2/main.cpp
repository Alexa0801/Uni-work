#include "UI.h"
#include<crtdbg.h>

int main() {
	{
	Repository repository("humans.txt");
	Controller controller(repository);
	UI ui(controller);
	ui.run();
	}
	_CrtDumpMemoryLeaks();
	return 0;
}