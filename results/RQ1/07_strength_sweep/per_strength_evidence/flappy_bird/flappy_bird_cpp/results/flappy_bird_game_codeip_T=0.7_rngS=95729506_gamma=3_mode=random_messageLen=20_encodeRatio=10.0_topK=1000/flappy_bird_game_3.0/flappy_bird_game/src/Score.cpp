#include "Score.h"

Score::Score() : score_(0) {}

void Score::update() {
    // Increment score when a pipe is passed
    score_++;
}

int Score::getValue() const {
    return score_;
}