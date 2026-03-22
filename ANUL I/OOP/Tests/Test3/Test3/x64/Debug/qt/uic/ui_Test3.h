/********************************************************************************
** Form generated from reading UI file 'Test3.ui'
**
** Created by: Qt User Interface Compiler version 6.9.0
**
** WARNING! All changes made in this file will be lost when recompiling UI file!
********************************************************************************/

#ifndef UI_TEST3_H
#define UI_TEST3_H

#include <QtCore/QVariant>
#include <QtWidgets/QApplication>
#include <QtWidgets/QLineEdit>
#include <QtWidgets/QListWidget>
#include <QtWidgets/QPushButton>
#include <QtWidgets/QWidget>

QT_BEGIN_NAMESPACE

class Ui_Test3Class
{
public:
    QListWidget *listWidget;
    QPushButton *addButton;
    QPushButton *solutionButton;
    QLineEdit *aLineEdit;
    QLineEdit *bLineEdit;
    QLineEdit *cLineEdit;

    void setupUi(QWidget *Test3Class)
    {
        if (Test3Class->objectName().isEmpty())
            Test3Class->setObjectName("Test3Class");
        Test3Class->resize(600, 400);
        listWidget = new QListWidget(Test3Class);
        listWidget->setObjectName("listWidget");
        listWidget->setGeometry(QRect(0, 0, 591, 301));
        addButton = new QPushButton(Test3Class);
        addButton->setObjectName("addButton");
        addButton->setGeometry(QRect(30, 340, 111, 24));
        solutionButton = new QPushButton(Test3Class);
        solutionButton->setObjectName("solutionButton");
        solutionButton->setGeometry(QRect(320, 340, 121, 24));
        aLineEdit = new QLineEdit(Test3Class);
        aLineEdit->setObjectName("aLineEdit");
        aLineEdit->setGeometry(QRect(150, 310, 113, 24));
        bLineEdit = new QLineEdit(Test3Class);
        bLineEdit->setObjectName("bLineEdit");
        bLineEdit->setGeometry(QRect(150, 340, 113, 24));
        cLineEdit = new QLineEdit(Test3Class);
        cLineEdit->setObjectName("cLineEdit");
        cLineEdit->setGeometry(QRect(150, 370, 113, 24));

        retranslateUi(Test3Class);

        QMetaObject::connectSlotsByName(Test3Class);
    } // setupUi

    void retranslateUi(QWidget *Test3Class)
    {
        Test3Class->setWindowTitle(QCoreApplication::translate("Test3Class", "Test3", nullptr));
        addButton->setText(QCoreApplication::translate("Test3Class", "Add equation", nullptr));
        solutionButton->setText(QCoreApplication::translate("Test3Class", "Compute solutions", nullptr));
        aLineEdit->setText(QString());
        bLineEdit->setText(QString());
        cLineEdit->setText(QString());
    } // retranslateUi

};

namespace Ui {
    class Test3Class: public Ui_Test3Class {};
} // namespace Ui

QT_END_NAMESPACE

#endif // UI_TEST3_H
