#pragma once

#include <QtWidgets/QWidget>
#include "ui_Test3.h"
#include "Repository.h"

class Test3 : public QWidget
{
    Q_OBJECT

public:
    Test3(Repository& repo, QWidget *parent = nullptr);
    ~Test3();

private slots:

    void onAddClicked();
    void onSolutionClicked();


private:
    void populateTable();

    Repository& repository;

    QListWidget* listWidget;
    QPushButton* addButton;
    QPushButton* solutionButton;
	QLineEdit* aLineEdit;
	QLineEdit* bLineEdit;
	QLineEdit* cLineEdit;

private:
    Ui::Test3Class ui;
};

