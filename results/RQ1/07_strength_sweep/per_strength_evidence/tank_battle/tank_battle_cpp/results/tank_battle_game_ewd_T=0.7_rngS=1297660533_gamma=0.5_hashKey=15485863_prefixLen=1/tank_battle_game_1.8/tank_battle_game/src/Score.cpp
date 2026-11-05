#include "Score.h"

// Default constructor initializes score to 0
Score::Score() : score_(0) {}

// Update the score when a tank is destroyed
void Score::update() {
    score_++;
}

// Get the current score
int Score::get_score() const {
    return score_;
}