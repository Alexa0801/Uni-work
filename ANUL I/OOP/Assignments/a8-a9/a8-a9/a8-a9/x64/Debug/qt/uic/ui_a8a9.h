/********************************************************************************
** Form generated from reading UI file 'a8a9.ui'
**
** Created by: Qt User Interface Compiler version 6.9.0
**
** WARNING! All changes made in this file will be lost when recompiling UI file!
********************************************************************************/

#ifndef UI_A8A9_H
#define UI_A8A9_H

#include <QtCore/QVariant>
#include <QtWidgets/QApplication>
#include <QtWidgets/QMainWindow>
#include <QtWidgets/QMenuBar>
#include <QtWidgets/QStatusBar>
#include <QtWidgets/QToolBar>
#include <QtWidgets/QWidget>

QT_BEGIN_NAMESPACE

class Ui_a8a9Class
{
public:
    QMenuBar *menuBar;
    QToolBar *mainToolBar;
    QWidget *centralWidget;
    QStatusBar *statusBar;

    void setupUi(QMainWindow *a8a9Class)
    {
        if (a8a9Class->objectName().isEmpty())
            a8a9Class->setObjectName("a8a9Class");
        a8a9Class->resize(600, 400);
        menuBar = new QMenuBar(a8a9Class);
        menuBar->setObjectName("menuBar");
        a8a9Class->setMenuBar(menuBar);
        mainToolBar = new QToolBar(a8a9Class);
        mainToolBar->setObjectName("mainToolBar");
        a8a9Class->addToolBar(mainToolBar);
        centralWidget = new QWidget(a8a9Class);
        centralWidget->setObjectName("centralWidget");
        a8a9Class->setCentralWidget(centralWidget);
        statusBar = new QStatusBar(a8a9Class);
        statusBar->setObjectName("statusBar");
        a8a9Class->setStatusBar(statusBar);

        retranslateUi(a8a9Class);

        QMetaObject::connectSlotsByName(a8a9Class);
    } // setupUi

    void retranslateUi(QMainWindow *a8a9Class)
    {
        a8a9Class->setWindowTitle(QCoreApplication::translate("a8a9Class", "a8a9", nullptr));
    } // retranslateUi

};

namespace Ui {
    class a8a9Class: public Ui_a8a9Class {};
} // namespace Ui

QT_END_NAMESPACE

#endif // UI_A8A9_H
