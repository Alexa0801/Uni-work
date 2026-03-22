#pragma once
#include <QAbstractTableModel>
#include <vector>
#include "Coat.h"
#include <qcolor.h>
#include <qbrush.h>

class BasketTableModel : public QAbstractTableModel {
    Q_OBJECT
public:
    explicit BasketTableModel(const std::vector<TrenchCoat>& basket, QObject* parent = nullptr)
        : QAbstractTableModel(parent), m_basket(basket) {
    }

    int rowCount(const QModelIndex& parent = QModelIndex()) const override {
        Q_UNUSED(parent);
        return static_cast<int>(m_basket.size());
    }
    int columnCount(const QModelIndex& parent = QModelIndex()) const override {
        Q_UNUSED(parent);
        return 3; // Size, Color, Price
    }
    QVariant data(const QModelIndex& index, int role = Qt::DisplayRole) const override {
        if (!index.isValid())
            return QVariant();

        if (role == Qt::BackgroundRole) {
            if (index.row() % 2 == 0) {
                return QBrush(QColor(46, 111, 64));
            }
        }

        if (role == Qt::DisplayRole) {
            const TrenchCoat& coat = m_basket[index.row()];
            switch (index.column()) {
            case 0: return coat.getSize();
            case 1: return QString::fromStdString(coat.getColor());
            case 2: return coat.getPrice();
            default: return QVariant();
            }
        }

        return QVariant();
    }
    QVariant headerData(int section, Qt::Orientation orientation, int role = Qt::DisplayRole) const override {
        if (role != Qt::DisplayRole || orientation != Qt::Horizontal)
            return QVariant();
        switch (section) {
        case 0: return "Size";
        case 1: return "Color";
        case 2: return "Price";
        default: return QVariant();
        }
    }
private:
    const std::vector<TrenchCoat>& m_basket;
};
