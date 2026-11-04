#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Update method implementation
void Score::update() {
    // Increment the score by 1
    score_++;
}

// GetScore method implementation
int Score::GetScore() const {
    return score_;
}