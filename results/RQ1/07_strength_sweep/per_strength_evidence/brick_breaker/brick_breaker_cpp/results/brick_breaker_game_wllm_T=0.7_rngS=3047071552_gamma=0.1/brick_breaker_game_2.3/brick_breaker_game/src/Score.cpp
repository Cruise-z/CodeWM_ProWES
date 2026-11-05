#include "Score.h"

// Constructor implementation
Score::Score() : points_(0) {
    // Initialize score to zero
}

// Destructor implementation
Score::~Score() {
    // No dynamic memory allocation, so nothing to clean up
}

// Update the score by adding points
void Score::update(int points) {
    points_ += points;
}

// Get the current score
int Score::getPoints() const {
    return points_;
}