#include "Score.h"

Score::Score() : score_(0) {}

Score::~Score() = default;

void Score::update() {
    // Increment score each time this method is called
    score_++;
}

int Score::getScore() const {
    return score_;
}