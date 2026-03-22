/********************************************************************************
** Form generated from reading UI file 'exam.ui'
**
** Created by: Qt User Interface Compiler version 6.9.0
**
** WARNING! All changes made in this file will be lost when recompiling UI file!
********************************************************************************/

#ifndef UI_EXAM_H
#define UI_EXAM_H

#include <QtCore/QVariant>
#include <QtWidgets/QApplication>
#include <QtWidgets/QLabel>
#include <QtWidgets/QLineEdit>
#include <QtWidgets/QListWidget>
#include <QtWidgets/QPushButton>
#include <QtWidgets/QWidget>

QT_BEGIN_NAMESPACE

class Ui_examClass
{
public:
    QLabel *statusLabel;
    QListWidget *ideas;
    QLineEdit *titleLine;
    QLineEdit *descriptionLine;
    QLineEdit *durationLine;
    QLabel *label;
    QLabel *label_2;
    QLabel *label_3;
    QPushButton *addBtn;
    QPushButton *acceptBtn;
    QPushButton *saveBtn;
    QPushButton *developBtn;

    void setupUi(QWidget *examClass)
    {
        if (examClass->objectName().isEmpty())
            examClass->setObjectName("examClass");
        examClass->resize(600, 400);
        statusLabel = new QLabel(examClass);
        statusLabel->setObjectName("statusLabel");
        statusLabel->setGeometry(QRect(10, 0, 49, 16));
        ideas = new QListWidget(examClass);
        ideas->setObjectName("ideas");
        ideas->setGeometry(QRect(10, 30, 591, 191));
        titleLine = new QLineEdit(examClass);
        titleLine->setObjectName("titleLine");
        titleLine->setGeometry(QRect(70, 250, 113, 24));
        descriptionLine = new QLineEdit(examClass);
        descriptionLine->setObjectName("descriptionLine");
        descriptionLine->setGeometry(QRect(70, 290, 113, 24));
        durationLine = new QLineEdit(examClass);
        durationLine->setObjectName("durationLine");
        durationLine->setGeometry(QRect(70, 330, 113, 24));
        label = new QLabel(examClass);
        label->setObjectName("label");
        label->setGeometry(QRect(10, 250, 49, 16));
        label_2 = new QLabel(examClass);
        label_2->setObjectName("label_2");
        label_2->setGeometry(QRect(10, 290, 61, 16));
        label_3 = new QLabel(examClass);
        label_3->setObjectName("label_3");
        label_3->setGeometry(QRect(10, 330, 49, 16));
        addBtn = new QPushButton(examClass);
        addBtn->setObjectName("addBtn");
        addBtn->setGeometry(QRect(40, 370, 80, 24));
        acceptBtn = new QPushButton(examClass);
        acceptBtn->setObjectName("acceptBtn");
        acceptBtn->setGeometry(QRect(250, 250, 80, 24));
        saveBtn = new QPushButton(examClass);
        saveBtn->setObjectName("saveBtn");
        saveBtn->setGeometry(QRect(250, 300, 80, 24));
        developBtn = new QPushButton(examClass);
        developBtn->setObjectName("developBtn");
        developBtn->setGeometry(QRect(250, 340, 80, 24));

        retranslateUi(examClass);

        QMetaObject::connectSlotsByName(examClass);
    } // setupUi

    void retranslateUi(QWidget *examClass)
    {
        examClass->setWindowTitle(QCoreApplication::translate("examClass", "exam", nullptr));
        statusLabel->setText(QCoreApplication::translate("examClass", "Position", nullptr));
        label->setText(QCoreApplication::translate("examClass", "Title", nullptr));
        label_2->setText(QCoreApplication::translate("examClass", "Description", nullptr));
        label_3->setText(QCoreApplication::translate("examClass", "Duration", nullptr));
        addBtn->setText(QCoreApplication::translate("examClass", "Add", nullptr));
        acceptBtn->setText(QCoreApplication::translate("examClass", "Accept", nullptr));
        saveBtn->setText(QCoreApplication::translate("examClass", "Save all", nullptr));
        developBtn->setText(QCoreApplication::translate("examClass", "Develop", nullptr));
    } // retranslateUi

};

namespace Ui {
    class examClass: public Ui_examClass {};
} // namespace Ui

QT_END_NAMESPACE

#endif // UI_EXAM_H
