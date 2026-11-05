#include "Score.h"

// Default constructor initializes score to 0
Score::Score() : score_(0) {}

// Update the score by incrementing it by 1
void Score::update() {
    score_++;
}

// Get the current score
int Score::get_score() const {
    return score_;
}