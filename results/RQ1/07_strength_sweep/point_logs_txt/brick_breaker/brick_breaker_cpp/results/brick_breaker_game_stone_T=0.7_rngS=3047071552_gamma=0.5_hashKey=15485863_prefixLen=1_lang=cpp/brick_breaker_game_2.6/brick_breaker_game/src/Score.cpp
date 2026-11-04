#include "Score.h"

// Constructor implementation
Score::Score(int points)
    : points_(points) {}

// Get current points
int Score::getPoints() const {
    return points_;
}

// Update score by adding points
void Score::update(int points) {
    points_ += points;
}

// Reset score to zero
void Score::reset() {
    points_ = 0;
}