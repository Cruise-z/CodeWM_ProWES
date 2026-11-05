#include "Score.h"

// Constructor implementation
Score::Score() 
    : score_(0) {
}

// Destructor implementation
Score::~Score() = default;

// Update method implementation
void Score::update() {
    // Increment score (this could be based on passing pipes or other game events)
    score_++;
}

// Get score method implementation
int Score::getScore() const {
    return score_;
}