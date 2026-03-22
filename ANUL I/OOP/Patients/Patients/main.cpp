#include "Patients.h"
#include <QtWidgets/QApplication>

int main(int argc, char *argv[])
{
    QApplication app(argc, argv);
    Service* service = new Service("doctors.txt", "pat.txt");
    for (auto* d : service->getDoctors()) {
        Patients* window = new Patients(service, d);
        window->setWindowTitle(QString::fromStdString(d->getName()));
        window->show();
    }
    return app.exec();
}
