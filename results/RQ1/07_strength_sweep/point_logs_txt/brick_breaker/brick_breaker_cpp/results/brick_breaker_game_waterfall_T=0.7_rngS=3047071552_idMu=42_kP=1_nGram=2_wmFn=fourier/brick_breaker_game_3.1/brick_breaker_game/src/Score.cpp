#include "Score.h"

Score::Score() : points_(0) {}

void Score::update(std::int32_t points) {
    points_ += points;
}

std::int32_t Score::getPoints() const {
    return points_;
}