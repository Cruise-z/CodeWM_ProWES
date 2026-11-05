#include "Score.h"

Score::Score()
    : points_(0) {
}

Score::~Score() = default;

void Score::update(int points) {
    points_ += points;
}

int Score::getPoints() const {
    return points_;
}