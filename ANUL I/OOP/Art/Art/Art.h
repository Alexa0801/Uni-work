#pragma once

#include <QtWidgets/QWidget>
#include "ui_Art.h"
#include "Service.h"


class Art : public QWidget, public Obs
{
    Q_OBJECT

public:
    Art(Service* service, User* user, QWidget *parent = nullptr);
    ~Art();

private:
	Service* service;
	User* user;
    void updateList();
	void update() override;
    Ui::ArtClass ui;
private slots:
    void onAddBtnClicked();
    void onItemSelected(int row);
	void onBidBtnClicked();
};

