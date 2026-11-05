#include "Score.h"

// Constructor implementation
Score::Score() 
    : score_(0) {}   // Initialize score to zero

// Update method implementation - increases score by 1
void Score::update() {
    score_ += 1;
}

// Get score getter
int Score::getScore() const {
    return score_;
}