#include "Score.h"

// Constructor implementation with default value
Score::Score(int points)
    : points_(points) {}

// Get current points implementation
int Score::getPoints() const {
    return points_;
}

// Update score implementation
void Score::update(int points) {
    points_ += points;
}