#include "Score.h"

// Constructor implementation
Score::Score() 
    : score_(0) {}    // Initialize score to zero

// Update method implementation
void Score::update() {
    // Increment score by 1
    score_++;
}

// Get score getter
int Score::getScore() const {
    return score_;
}