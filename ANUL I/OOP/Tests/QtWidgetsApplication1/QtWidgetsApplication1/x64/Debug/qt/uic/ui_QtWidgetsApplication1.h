/********************************************************************************
** Form generated from reading UI file 'QtWidgetsApplication1.ui'
**
** Created by: Qt User Interface Compiler version 6.9.0
**
** WARNING! All changes made in this file will be lost when recompiling UI file!
********************************************************************************/

#ifndef UI_QTWIDGETSAPPLICATION1_H
#define UI_QTWIDGETSAPPLICATION1_H

#include <QtCore/QVariant>
#include <QtWidgets/QApplication>
#include <QtWidgets/QLineEdit>
#include <QtWidgets/QListWidget>
#include <QtWidgets/QPushButton>
#include <QtWidgets/QWidget>

QT_BEGIN_NAMESPACE

class Ui_QtWidgetsApplication1Class
{
public:
    QListWidget *listWidget;
    QPushButton *filterButton;
    QPushButton *totalButton;
    QLineEdit *lineEdit;

    void setupUi(QWidget *QtWidgetsApplication1Class)
    {
        if (QtWidgetsApplication1Class->objectName().isEmpty())
            QtWidgetsApplication1Class->setObjectName("QtWidgetsApplication1Class");
        QtWidgetsApplication1Class->resize(600, 400);
        listWidget = new QListWidget(QtWidgetsApplication1Class);
        listWidget->setObjectName("listWidget");
        listWidget->setGeometry(QRect(0, 0, 601, 341));
        filterButton = new QPushButton(QtWidgetsApplication1Class);
        filterButton->setObjectName("filterButton");
        filterButton->setGeometry(QRect(40, 360, 80, 24));
        totalButton = new QPushButton(QtWidgetsApplication1Class);
        totalButton->setObjectName("totalButton");
        totalButton->setGeometry(QRect(160, 360, 80, 24));
        lineEdit = new QLineEdit(QtWidgetsApplication1Class);
        lineEdit->setObjectName("lineEdit");
        lineEdit->setGeometry(QRect(250, 360, 221, 24));

        retranslateUi(QtWidgetsApplication1Class);

        QMetaObject::connectSlotsByName(QtWidgetsApplication1Class);
    } // setupUi

    void retranslateUi(QWidget *QtWidgetsApplication1Class)
    {
        QtWidgetsApplication1Class->setWindowTitle(QCoreApplication::translate("QtWidgetsApplication1Class", "QtWidgetsApplication1", nullptr));
        filterButton->setText(QCoreApplication::translate("QtWidgetsApplication1Class", "Filter", nullptr));
        totalButton->setText(QCoreApplication::translate("QtWidgetsApplication1Class", "Total", nullptr));
    } // retranslateUi

};

namespace Ui {
    class QtWidgetsApplication1Class: public Ui_QtWidgetsApplication1Class {};
} // namespace Ui

QT_END_NAMESPACE

#endif // UI_QTWIDGETSAPPLICATION1_H
