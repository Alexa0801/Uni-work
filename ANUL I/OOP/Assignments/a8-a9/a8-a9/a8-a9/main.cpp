#include <QApplication>
#include <QInputDialog>
#include "a8a9.h" 

int main(int argc, char* argv[])
{
    QApplication app(argc, argv);

    Repository repo("trench-coats.txt"); 

    // Ask user for mode
    QStringList modes;
    modes << "Admin" << "User";
    bool ok = false;
    QString mode = QInputDialog::getItem(nullptr, "Select Mode", "Choose mode:", modes, 0, false, &ok);

    if (!ok) return 0;

    QWidget* window = nullptr;
    if (mode == "Admin") {
        window = new AdminWindow(repo);
    }
    else {
        window = new UserWindow(repo);
    }
    window->show();

    int result = app.exec();
    delete window;
    return result;
}
