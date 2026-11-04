#include "Score.h"

Score::Score()
    : score_(0) {}

Score::~Score() = default;

void Score::update() {
    score_ += 10;  // Increment score by 10 when a brick is destroyed
}

int Score::getScore() const {
    return score_;
}

void Score::reset() {
    score_ = 0;
}