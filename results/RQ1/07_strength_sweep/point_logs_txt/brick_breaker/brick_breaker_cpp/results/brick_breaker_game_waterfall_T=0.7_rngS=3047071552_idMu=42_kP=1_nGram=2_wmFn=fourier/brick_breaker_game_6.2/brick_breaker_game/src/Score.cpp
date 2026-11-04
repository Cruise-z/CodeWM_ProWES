#include "Score.h"

Score::Score()
    : score_(0) {}

Score::~Score() = default;

void Score::update(int points) {
    score_ += points;
}

int Score::getScore() const {
    return score_;
}

void Score::reset() {
    score_ = 0;
}