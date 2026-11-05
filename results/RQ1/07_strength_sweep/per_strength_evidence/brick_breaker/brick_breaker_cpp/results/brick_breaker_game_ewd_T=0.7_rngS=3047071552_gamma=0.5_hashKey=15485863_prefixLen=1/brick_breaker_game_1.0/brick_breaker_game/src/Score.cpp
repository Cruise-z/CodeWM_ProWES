#include "Score.h"

// Constructor implementation with default value
Score::Score(int points)
    : points_(points) {}

// Getter for current points
int Score::getPoints() const {
    return points_;
}

// Update score by adding points
void Score::update(int points) {
    points_ += points;
}