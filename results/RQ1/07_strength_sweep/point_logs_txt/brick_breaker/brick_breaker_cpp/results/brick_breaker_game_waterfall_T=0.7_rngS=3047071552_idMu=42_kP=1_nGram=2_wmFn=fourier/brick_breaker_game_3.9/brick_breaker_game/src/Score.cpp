#include "Score.h"

Score::Score()
    : points_(0) {}

void Score::update() {
    points_ += 10;
}

int Score::get_points() const {
    return points_;
}