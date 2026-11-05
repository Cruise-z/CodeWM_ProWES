#include "Score.h"

Score::Score() : score_(0) {}

Score::~Score() = default;

void Score::update() {
    // Increment score each time this function is called
    // In a real implementation, this would be based on game events
    score_++;
}

int Score::get_score() const {
    return score_;
}