#include "Score.h"

Score::Score()
    : points_(0) {}

void Score::update(int points) {
    points_ += points;
}

int Score::get_points() const {
    return points_;
}