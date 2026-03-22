/********************************************************************************
** Form generated from reading UI file 'Art.ui'
**
** Created by: Qt User Interface Compiler version 6.9.0
**
** WARNING! All changes made in this file will be lost when recompiling UI file!
********************************************************************************/

#ifndef UI_ART_H
#define UI_ART_H

#include <QtCore/QVariant>
#include <QtWidgets/QApplication>
#include <QtWidgets/QComboBox>
#include <QtWidgets/QLabel>
#include <QtWidgets/QLineEdit>
#include <QtWidgets/QListWidget>
#include <QtWidgets/QPushButton>
#include <QtWidgets/QWidget>

QT_BEGIN_NAMESPACE

class Ui_ArtClass
{
public:
    QListWidget *itemsList;
    QComboBox *comboBox;
    QPushButton *addBtn;
    QLineEdit *name;
    QLineEdit *category;
    QLineEdit *price;
    QLabel *label;
    QLabel *label_2;
    QLabel *label_3;
    QListWidget *offers;
    QPushButton *bidBtn;
    QLineEdit *biddedPrice;
    QLineEdit *biddedDate;
    QLabel *label_4;

    void setupUi(QWidget *ArtClass)
    {
        if (ArtClass->objectName().isEmpty())
            ArtClass->setObjectName("ArtClass");
        ArtClass->resize(600, 400);
        itemsList = new QListWidget(ArtClass);
        itemsList->setObjectName("itemsList");
        itemsList->setGeometry(QRect(0, 10, 601, 192));
        comboBox = new QComboBox(ArtClass);
        comboBox->setObjectName("comboBox");
        comboBox->setGeometry(QRect(0, 210, 101, 21));
        addBtn = new QPushButton(ArtClass);
        addBtn->setObjectName("addBtn");
        addBtn->setGeometry(QRect(10, 240, 80, 24));
        name = new QLineEdit(ArtClass);
        name->setObjectName("name");
        name->setGeometry(QRect(10, 280, 113, 24));
        category = new QLineEdit(ArtClass);
        category->setObjectName("category");
        category->setGeometry(QRect(10, 320, 113, 24));
        price = new QLineEdit(ArtClass);
        price->setObjectName("price");
        price->setGeometry(QRect(10, 360, 113, 24));
        label = new QLabel(ArtClass);
        label->setObjectName("label");
        label->setGeometry(QRect(130, 280, 49, 16));
        label_2 = new QLabel(ArtClass);
        label_2->setObjectName("label_2");
        label_2->setGeometry(QRect(130, 320, 49, 16));
        label_3 = new QLabel(ArtClass);
        label_3->setObjectName("label_3");
        label_3->setGeometry(QRect(130, 360, 49, 16));
        offers = new QListWidget(ArtClass);
        offers->setObjectName("offers");
        offers->setGeometry(QRect(350, 210, 191, 171));
        bidBtn = new QPushButton(ArtClass);
        bidBtn->setObjectName("bidBtn");
        bidBtn->setGeometry(QRect(230, 240, 80, 24));
        biddedPrice = new QLineEdit(ArtClass);
        biddedPrice->setObjectName("biddedPrice");
        biddedPrice->setGeometry(QRect(230, 280, 113, 24));
        biddedDate = new QLineEdit(ArtClass);
        biddedDate->setObjectName("biddedDate");
        biddedDate->setGeometry(QRect(230, 320, 113, 24));
        label_4 = new QLabel(ArtClass);
        label_4->setObjectName("label_4");
        label_4->setGeometry(QRect(240, 350, 91, 20));

        retranslateUi(ArtClass);

        QMetaObject::connectSlotsByName(ArtClass);
    } // setupUi

    void retranslateUi(QWidget *ArtClass)
    {
        ArtClass->setWindowTitle(QCoreApplication::translate("ArtClass", "Art", nullptr));
        comboBox->setCurrentText(QString());
        addBtn->setText(QCoreApplication::translate("ArtClass", "Add", nullptr));
        label->setText(QCoreApplication::translate("ArtClass", "Name", nullptr));
        label_2->setText(QCoreApplication::translate("ArtClass", "Category", nullptr));
        label_3->setText(QCoreApplication::translate("ArtClass", "Price", nullptr));
        bidBtn->setText(QCoreApplication::translate("ArtClass", "bid", nullptr));
        label_4->setText(QCoreApplication::translate("ArtClass", "YYYY-MM-DD", nullptr));
    } // retranslateUi

};

namespace Ui {
    class ArtClass: public Ui_ArtClass {};
} // namespace Ui

QT_END_NAMESPACE

#endif // UI_ART_H
