#include "Art.h"
#include <QtWidgets/QApplication>

int main(int argc, char *argv[])
{
    QApplication app(argc, argv);
	Service* service = new Service("users.txt", "items.txt");
	for (auto* user : service->getUsers())
	{
		Art* window = new Art(service, user);
		window->setWindowTitle(QString::fromStdString(user->getName()));
		window->show();
	}
    return app.exec();
}
