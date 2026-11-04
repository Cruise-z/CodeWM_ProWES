#include "Score.h"

Score::Score() : score_(0) {}

Score::~Score() = default;

void Score::update() {
    // Increment score when pipe is passed
    score_++;
}

int Score::get_score() const {
    return score_;
}