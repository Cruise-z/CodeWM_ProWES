#include "Score.h"

Score::Score(int initial_points) : points_(initial_points) {}

void Score::update(int points) {
    points_ += points;
}

int Score::get_points() const {
    return points_;
}