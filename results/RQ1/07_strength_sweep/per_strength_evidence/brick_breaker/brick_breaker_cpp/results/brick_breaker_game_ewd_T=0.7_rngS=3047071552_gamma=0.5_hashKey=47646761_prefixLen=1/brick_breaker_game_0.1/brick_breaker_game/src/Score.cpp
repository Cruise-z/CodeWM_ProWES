#include "Score.h"

Score::Score()
    : score_(0) {}

int Score::getScore() const {
    return score_;
}

void Score::update(int points) {
    score_ += points;
}