#include "Score.h"

// Constructor implementation
Score::Score() 
    : score_(0) {   // Initialize score to 0
}

// Destructor implementation
Score::~Score() = default;

// Update method implementation - increments the score by 1
void Score::update() {
    score_ += 1;
}

// getScore method implementation - returns current score
int Score::getScore() const {
    return score_;
}