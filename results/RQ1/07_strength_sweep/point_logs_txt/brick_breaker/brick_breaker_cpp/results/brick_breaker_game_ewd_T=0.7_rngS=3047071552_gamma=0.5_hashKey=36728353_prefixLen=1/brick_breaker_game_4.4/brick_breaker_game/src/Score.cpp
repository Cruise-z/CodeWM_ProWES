#include "Score.h"

Score::Score()
    : points_(0) {}

void Score::update(int points) {
    points_ += points;
}

int Score::getScore() const {
    return points_;
}