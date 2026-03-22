/********************************************************************************
** Form generated from reading UI file 'Patients.ui'
**
** Created by: Qt User Interface Compiler version 6.9.0
**
** WARNING! All changes made in this file will be lost when recompiling UI file!
********************************************************************************/

#ifndef UI_PATIENTS_H
#define UI_PATIENTS_H

#include <QtCore/QVariant>
#include <QtWidgets/QApplication>
#include <QtWidgets/QCheckBox>
#include <QtWidgets/QListWidget>
#include <QtWidgets/QWidget>

QT_BEGIN_NAMESPACE

class Ui_PatientsClass
{
public:
    QListWidget *patientsList;
    QCheckBox *checkBox;

    void setupUi(QWidget *PatientsClass)
    {
        if (PatientsClass->objectName().isEmpty())
            PatientsClass->setObjectName("PatientsClass");
        PatientsClass->resize(600, 400);
        patientsList = new QListWidget(PatientsClass);
        patientsList->setObjectName("patientsList");
        patientsList->setGeometry(QRect(0, 0, 601, 241));
        checkBox = new QCheckBox(PatientsClass);
        checkBox->setObjectName("checkBox");
        checkBox->setGeometry(QRect(40, 260, 141, 22));

        retranslateUi(PatientsClass);

        QMetaObject::connectSlotsByName(PatientsClass);
    } // setupUi

    void retranslateUi(QWidget *PatientsClass)
    {
        PatientsClass->setWindowTitle(QCoreApplication::translate("PatientsClass", "Patients", nullptr));
        checkBox->setText(QCoreApplication::translate("PatientsClass", "Current patients", nullptr));
    } // retranslateUi

};

namespace Ui {
    class PatientsClass: public Ui_PatientsClass {};
} // namespace Ui

QT_END_NAMESPACE

#endif // UI_PATIENTS_H
