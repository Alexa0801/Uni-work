#pragma once

#include <QtWidgets/QWidget>
#include "ui_QtWidgetsApplication1.h"
#include "Repository.h"

class QtWidgetsApplication1 : public QWidget
{
    Q_OBJECT

public:
    QtWidgetsApplication1(Repository& repo, QWidget *parent = nullptr);
    ~QtWidgetsApplication1();

private slots:

	void onLineEditTextChanged(const QString& text);
	void onTotalClicked();
    void onFilterClicked();


private:
    void populateTable();

    Repository& repository;
   
	QListWidget* listWidget;
    QPushButton* filterButton;
    QPushButton* totalButton;
    QLineEdit* lineEdit;

private:
    Ui::QtWidgetsApplication1Class ui;
};

