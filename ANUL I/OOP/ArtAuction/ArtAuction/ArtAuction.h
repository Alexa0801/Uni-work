#pragma once

#include <QtWidgets/QWidget>
#include "ui_ArtAuction.h"

class ArtAuction : public QWidget
{
    Q_OBJECT

public:
    ArtAuction(QWidget *parent = nullptr);
    ~ArtAuction();

private:
    Ui::ArtAuctionClass ui;
};

