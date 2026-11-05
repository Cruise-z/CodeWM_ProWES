#include "Score.h"

Score::Score()
    : score_(0) {}

int Score::getScore() const {
    return score_;
}

void Score::update() {
    score_ += 10;  // Each brick destroyed gives 10 points
}