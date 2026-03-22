#include "exam.h"
#include <QtWidgets/QApplication>

int main(int argc, char *argv[])
{
    QApplication app(argc, argv);
	Service* service = new Service("researchers.txt", "ideas.txt");
	for (auto* r : service->getResearchers())
	{
		exam* window = new exam(service, r);
		window->setWindowTitle(QString::fromStdString(r->getName()));
		window->show();
	}
    return app.exec();
}
