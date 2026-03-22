#pragma once

#include <QtWidgets/QWidget>
#include "ui_exam.h"
#include "Service.h"

class exam : public QWidget 
{
    Q_OBJECT

public:
    exam(Service* service, Researcher* researcher, QWidget *parent = nullptr);
    ~exam();

private:
    Service* service;
    Researcher* researcher;
    void updateTable();
    bool hasAccepted(Researcher* r);
    Ui::examClass ui;

private slots:
    void onAddClicked();
    void onAcceptClicked();
    void onSaveClicked();
    void onDevelopClicked();
};

