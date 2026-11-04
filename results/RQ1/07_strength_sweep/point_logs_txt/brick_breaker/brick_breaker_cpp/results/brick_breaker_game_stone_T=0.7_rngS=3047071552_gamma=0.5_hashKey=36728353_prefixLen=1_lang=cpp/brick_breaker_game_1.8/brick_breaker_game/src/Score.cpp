#include "Score.h"

// Constructor initializes score to zero
Score::Score(int points) : points_(points) {}

// Update score when a brick is destroyed
void Score::update() {
    points_++;
}

// Get current score
int Score::get_points() const {
    return points_;
}

// Reset score to zero
void Score::reset() {
    points_ = 0;
}