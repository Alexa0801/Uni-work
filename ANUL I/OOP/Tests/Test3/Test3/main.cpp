#include "Test3.h"
#include <QtWidgets/QApplication>

int main(int argc, char *argv[])
{
    QApplication app(argc, argv);
	Repository repository;
    Test3 window(repository);
    window.show();
    return app.exec();
}
