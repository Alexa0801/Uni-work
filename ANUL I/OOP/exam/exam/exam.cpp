#include "exam.h"
#include "qlistwidget.h"
#include <qmessagebox.h>
exam::exam(Service* service, Researcher* researcher, QWidget *parent)
    : QWidget(parent)
{
    this->service = service;
    this->researcher = researcher;
    ui.setupUi(this);
    if (researcher->getPosition() != "senior")
    {
        this->ui.acceptBtn->hide();
        this->ui.saveBtn->hide();
    }
    if (!hasAccepted(researcher))
        this->ui.developBtn->hide();
    connect(this->ui.addBtn, &QPushButton::clicked, this, &exam::onAddClicked);
    connect(this->ui.acceptBtn, &QPushButton::clicked, this, &exam::onAcceptClicked);
    connect(this->ui.saveBtn, &QPushButton::clicked, this, &exam::onSaveClicked);
    connect(this->ui.developBtn, &QPushButton::clicked, this, &exam::onDevelopClicked);

    this->updateTable();
}

exam::~exam()
{}

void exam::updateTable()
{
    this->ui.ideas->clear();
    vector<Idea*> ideas = this->service->getSortedByDuration();
    this->ui.statusLabel->setText(QString::fromStdString(researcher->getPosition()));
    for (auto i : ideas)
    {
        QListWidgetItem* itemWidget = new QListWidgetItem(QString::fromStdString(i->getTitle()) + " " + QString::fromStdString(i->getStatus()) + " " +QString::fromStdString(i->getCreator()) + " " + QString::fromStdString(std::to_string(i->getDuration())));
        this->ui.ideas->addItem(itemWidget);
    }
}

bool exam::hasAccepted(Researcher* r)
{
    vector<Idea*> ideas = this->service->getSortedByDuration();
    for (auto i : ideas) {
        if (i->getCreator() == r->getName() && i->getStatus() == "accepted")
            return true;
    }
    return false;
    
}

void exam::onAddClicked() {
    Idea* idea = new Idea();
    string title = this->ui.titleLine->text().toStdString();
    string description = this->ui.descriptionLine->text().toStdString();
    int duration = this->ui.durationLine->text().toInt();
    QMessageBox box;
    if (title.empty())
    {
        box.information(this, "Warning", "Title cannot be empty");
        return;
    }
    if (duration != 1 && duration != 2 && duration != 3) {
        box.information(this, "Warning", "Duration must be 1, 2, 3");
        return;
    }

    string creator = researcher->getName();
    string status = "proposed";

    idea->setTitle(title);
    idea->setDescription(description);
    idea->setDuration(duration);
    idea->setCreator(creator);
    idea->setStatus(status);

    this->service->addIdea(idea);
    this->updateTable();
}
void exam::onAcceptClicked() {
    Idea* idea = this->service->getSortedByDuration()[this->ui.ideas->currentRow()];
    Idea* oldIdea = this->service->getSortedByDuration()[this->ui.ideas->currentRow()];
    QMessageBox m;
    if (idea->getStatus() != "proposed")
    {
        m.information(this, "Warning", "Idea is already accepted");
        return;
    }
    idea->setStatus("accepted");
    this->service->updateIdea(oldIdea, idea);
    this->updateTable();
}

void exam::onSaveClicked()
{
    this->service->saveAll();
}

void exam::onDevelopClicked()
{
    for (auto i : service->getSortedByDuration()) {
        if (i->getCreator() == researcher->getName() && i->getStatus() == "accepted")
        {
            QMessageBox box;
			string title = i->getTitle();
            string description = i->getDescription();
            box.information(this, QString::fromStdString(title), QString::fromStdString(description));
         
        }
    }
}
