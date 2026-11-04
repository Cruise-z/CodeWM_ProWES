#include "Score.h"

// Constructor implementation
Score::Score() : points_(0) {}

// Destructor implementation
Score::~Score() = default;

// Get the current score
int Score::getPoints() const {
    return points_;
}

// Update the score by adding points
void Score::update(int points) {
    points_ += points;
}