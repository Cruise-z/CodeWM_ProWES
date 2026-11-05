#include "Score.h"

Score::Score(int points) : points_(points) {}

void Score::update(int points) {
    points_ += points;
}

int Score::getPoints() const {
    return points_;
}