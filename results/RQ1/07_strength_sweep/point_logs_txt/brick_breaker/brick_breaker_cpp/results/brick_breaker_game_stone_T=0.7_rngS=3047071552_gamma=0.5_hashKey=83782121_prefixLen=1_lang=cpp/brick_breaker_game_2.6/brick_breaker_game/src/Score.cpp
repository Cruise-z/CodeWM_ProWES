#include "Score.h"

// Constructor implementation
Score::Score(int initial_points)
    : points_(initial_points) {}

// Update the score by adding points
void Score::update(int points) {
    points_ += points;
}

// Get the current score
int Score::getPoints() const {
    return points_;
}