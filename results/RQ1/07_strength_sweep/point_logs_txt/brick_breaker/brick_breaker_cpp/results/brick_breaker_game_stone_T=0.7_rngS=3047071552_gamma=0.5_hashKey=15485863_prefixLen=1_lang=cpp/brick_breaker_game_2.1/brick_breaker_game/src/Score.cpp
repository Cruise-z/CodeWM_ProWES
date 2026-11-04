#include "Score.h"

// Constructor implementation with default value
Score::Score(int points)
    : points_(points) {}

// Update the score when a brick is destroyed
void Score::update(const int points_to_add) {
    points_ += points_to_add;
}

// Get current score
int Score::getPoints() const {
    return points_;
}

// Reset score to zero
void Score::reset() {
    points_ = 0;
}