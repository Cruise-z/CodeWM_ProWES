#include "Score.h"

Score::Score()
    : score_(0) {}

Score::~Score() = default;

void Score::update() {
    // Increment score when bird passes a pipe
    score_++;
}

int Score::get_score() const {
    return score_;
}