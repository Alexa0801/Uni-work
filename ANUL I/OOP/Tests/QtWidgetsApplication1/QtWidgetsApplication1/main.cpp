#include "QtWidgetsApplication1.h"
#include <QtWidgets/QApplication>

int main(int argc, char *argv[])
{
    QApplication app(argc, argv);
	Repository repo; 
    QtWidgetsApplication1 window(repo);
    window.show();
    return app.exec();
}
