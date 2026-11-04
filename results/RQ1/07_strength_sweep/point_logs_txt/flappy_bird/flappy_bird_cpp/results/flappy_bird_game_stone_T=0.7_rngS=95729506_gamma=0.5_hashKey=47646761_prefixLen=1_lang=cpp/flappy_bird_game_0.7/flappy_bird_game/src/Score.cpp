#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Update action increments the score
void Score::update() {
    score_++;
}

// Get current score
int Score::get_score() const {
    return score_;
}