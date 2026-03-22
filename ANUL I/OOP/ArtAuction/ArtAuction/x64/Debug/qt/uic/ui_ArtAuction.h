/********************************************************************************
** Form generated from reading UI file 'ArtAuction.ui'
**
** Created by: Qt User Interface Compiler version 6.9.0
**
** WARNING! All changes made in this file will be lost when recompiling UI file!
********************************************************************************/

#ifndef UI_ARTAUCTION_H
#define UI_ARTAUCTION_H

#include <QtCore/QVariant>
#include <QtWidgets/QApplication>
#include <QtWidgets/QWidget>

QT_BEGIN_NAMESPACE

class Ui_ArtAuctionClass
{
public:

    void setupUi(QWidget *ArtAuctionClass)
    {
        if (ArtAuctionClass->objectName().isEmpty())
            ArtAuctionClass->setObjectName("ArtAuctionClass");
        ArtAuctionClass->resize(600, 400);

        retranslateUi(ArtAuctionClass);

        QMetaObject::connectSlotsByName(ArtAuctionClass);
    } // setupUi

    void retranslateUi(QWidget *ArtAuctionClass)
    {
        ArtAuctionClass->setWindowTitle(QCoreApplication::translate("ArtAuctionClass", "ArtAuction", nullptr));
    } // retranslateUi

};

namespace Ui {
    class ArtAuctionClass: public Ui_ArtAuctionClass {};
} // namespace Ui

QT_END_NAMESPACE

#endif // UI_ARTAUCTION_H
