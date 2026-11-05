#include "Score.h"

// Constructor implementation - initialize score to specified value or zero
Score::Score(int initial_points)
    : points_(initial_points) {}

// Update score by adding points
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