#include "Score.h"

Score::Score()
    : points_(0) {}

Score::~Score() = default;

int Score::getPoints() const {
    return points_;
}

void Score::update(int points) {
    points_ += points;
}