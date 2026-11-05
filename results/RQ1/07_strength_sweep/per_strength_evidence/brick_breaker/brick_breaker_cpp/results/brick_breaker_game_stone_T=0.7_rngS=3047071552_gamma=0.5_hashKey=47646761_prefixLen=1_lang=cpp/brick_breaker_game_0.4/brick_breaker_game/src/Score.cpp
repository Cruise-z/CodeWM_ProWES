#include "Score.h"

// Constructor implementation
Score::Score(int initial_points)
    : points_(initial_points) {}

// Get current score
int Score::getPoints() const {
    return points_;
}

// Update score when brick is destroyed
void Score::update(const int points_to_add) {
    points_ += points_to_add;
}

// Reset score to zero
void Score::reset() {
    points_ = 0;
}