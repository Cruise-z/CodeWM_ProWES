#include "Score.h"

// Constructor implementation
Score::Score() 
    : score_(0) {}    // Initialize score to zero

// Update method implementation - increments the score by 1
void Score::update() {
    score_++;
}

// Get score getter
int Score::getScore() const {
    return score_;
}