#pragma once

#include <QWidget>
#include <QTableWidget>
#include <QPushButton>
#include <QComboBox>
#include <QVBoxLayout>
#include <QHBoxLayout>
#include <vector>
#include "Repository.h"
#include "Coat.h"
#include <QNetworkAccessManager>
#include <QNetworkReply>
#include <QUrl>
#include <QBuffer>
#include <QLabel>
#include "CsvFileHandler.h"
#include "HtmlFileHandler.h"
#include "UserService.h"
#include <stack>
#include "ConcreteCommands.h"


// AdminWindow: for admin mode
class AdminWindow : public QWidget {
    Q_OBJECT

public:
    AdminWindow(Repository& repo, QWidget* parent = nullptr);

private slots:
    void onAddClicked();
    void onRemoveClicked();
    void onUpdateClicked();
    void onUndoClicked();
    void onRedoClicked();
    void onDisplayModeChanged(const QString&);

private:
    void populateTable();

    Repository& repository;
    QTableWidget* table;
    QComboBox* displayModeComboBox;
    QPushButton* addButton;
    QPushButton* removeButton;
    QPushButton* updateButton;
    QPushButton* undoButton;
    QPushButton* redoButton;

    std::stack<std::unique_ptr<UndoRedoCommand>> undoStack;
    std::stack<std::unique_ptr<UndoRedoCommand>> redoStack;

};

// UserWindow: for user mode
class UserWindow : public QWidget {
    Q_OBJECT

public:
    UserWindow(Repository& repo, QWidget* parent = nullptr);

private slots:
    void onNextClicked();
    void onAddToBasketClicked();
    void onShowBasketClicked();
    void onSaveBasketClicked();
    void onDisplayBasketClicked();

private:
    void populateTable(const std::vector<TrenchCoat>& coats);
    void showCurrentCoat();

    Repository& repository;
    QTableWidget* table;
    std::vector<TrenchCoat> basket;
    std::vector<TrenchCoat> coatsToIterate;
    int currentCoatIndex;
    QPushButton* nextButton;
    QPushButton* addToBasketButton;
    QPushButton* showBasketButton;
    QPushButton* saveBasketButton;
    QPushButton* displayBasketButton;
    QComboBox* fileTypeComboBox;
};

class ImageLabel : public QLabel {
    Q_OBJECT
public:
    ImageLabel(const QString& url, QWidget* parent = nullptr)
        : QLabel(parent), manager(new QNetworkAccessManager(this))
    {
        setAlignment(Qt::AlignCenter);
        setText("Loading...");
        QUrl qurl(url);
        if (qurl.isLocalFile()) {
            QPixmap pixmap;
            if (pixmap.load(qurl.toLocalFile())) {
                originalPixmap = pixmap;
                setScaledPixmap();
            }
            else {
                setText("No Image");
            }
        }
        else {
            QNetworkRequest request(qurl);
            QNetworkReply* reply = manager->get(request);
            connect(reply, &QNetworkReply::finished, this, [this, reply]() {
                if (reply->error() == QNetworkReply::NoError) {
                    QByteArray data = reply->readAll();
                    QPixmap pixmap;
                    if (pixmap.loadFromData(data)) {
                        originalPixmap = pixmap;
                        setScaledPixmap();
                    }
                    else {
                        setText("No Image");
                    }
                }
                else {
                    setText("No Image");
                }
                reply->deleteLater();
                });
        }
    }

protected:
    void resizeEvent(QResizeEvent* event) override {
        QLabel::resizeEvent(event);
        setScaledPixmap();
    }

private:
    void setScaledPixmap() {
        if (!originalPixmap.isNull()) {
            setPixmap(originalPixmap.scaled(size(), Qt::KeepAspectRatio, Qt::SmoothTransformation));
        }
    }

    QNetworkAccessManager* manager;
    QPixmap originalPixmap;
};
