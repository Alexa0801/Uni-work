#pragma once

#include <QtWidgets/QWidget>
#include "ui_Patients.h"
#include "Service.h"

class Patients : public QWidget
{
    Q_OBJECT

public:
    Patients(Service* service, Doctor* doc, QWidget *parent = nullptr);
    ~Patients();

private:
    Service* service;
    Doctor* doctor;
    void updateList();
    Ui::PatientsClass ui;
};

