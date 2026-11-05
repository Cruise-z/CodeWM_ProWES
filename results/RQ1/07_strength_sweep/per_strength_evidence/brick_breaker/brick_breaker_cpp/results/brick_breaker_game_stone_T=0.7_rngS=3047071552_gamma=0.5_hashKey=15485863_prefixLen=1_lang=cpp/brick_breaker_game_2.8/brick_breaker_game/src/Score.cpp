#include "Score.h"

// Constructor implementation with default value
Score::Score(int points)
    : points_(points) {}

// Update the score
void Score::update(int points) {
    points_ += points;
}

// Get current score
int Score::get_points() const {
    return points_;
}

// Reset score to zero
void Score::reset() {
    points_ = 0;
}