#include "Score.h"

// Constructor implementation
Score::Score() : points_(0) {}

// Get the current score points
int Score::getPoints() const {
    return points_;
}

// Update the score by adding points
void Score::update(int points) {
    points_ += points;
}