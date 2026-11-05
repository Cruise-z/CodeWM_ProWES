#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Update method implementation
void Score::update() {
    // Increment the score when a pipe is passed
    score_++;
}

// Get score getter
int Score::getScore() const {
    return score_;
}