#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Update method implementation
void Score::update() {
    // Increment score by 1
    score_++;
}

// Get score method implementation
int Score::getScore() const {
    return score_;
}