#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Destructor implementation
Score::~Score() = default;

// Update the score when a brick is destroyed
void Score::update() {
    score_ += 10;  // Increase score by 10 points for each brick destroyed
}

// Get the current score
int Score::getScore() const {
    return score_;
}

// Reset the score to zero
void Score::reset() {
    score_ = 0;
}