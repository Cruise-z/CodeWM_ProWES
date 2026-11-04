#include "Score.h"

// Default constructor initializes score to zero
Score::Score() : points_(0) {}

// Update the score by adding points
void Score::update(int points) {
    points_ += points;
}

// Get the current score
int Score::getPoints() const {
    return points_;
}