#include "Score.h"

// Constructor implementation
Score::Score() 
    : score_(0) {}

// Update method implementation
void Score::update() {
    // Increment score when pipe is passed
    score_++;
}

// Get score
int Score::getScore() const {
    return score_;
}