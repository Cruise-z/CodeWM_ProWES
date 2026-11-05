#include "Score.h"

Score::Score() : points_(0) {}

int Score::get_points() const {
    return points_;
}

void Score::update() {
    points_ += 100;
}