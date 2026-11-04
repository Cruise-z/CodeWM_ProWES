#include "Score.h"

Score::Score() : score_(0) {}

int Score::get_score() const {
    return score_;
}

void Score::update(int points) {
    score_ += points;
}

void Score::reset() {
    score_ = 0;
}