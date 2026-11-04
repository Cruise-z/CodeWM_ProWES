#include "Score.h"

Score::Score(int initial_points)
    : points_(initial_points) {}

void Score::update(int points) {
    points_ += points;
}

int Score::getPoints() const {
    return points_;
}