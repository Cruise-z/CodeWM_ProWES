#include "Score.h"

// Constructor implementation
Score::Score() 
    : score_(0) {}    // Initialize score to zero

// Destructor implementation
Score::~Score() = default;

// Update method implementation - increases the score by 1
void Score::update() {
    score_ += 1;
}

// GetScore method implementation - returns current score
int Score::GetScore() const {
    return score_;
}