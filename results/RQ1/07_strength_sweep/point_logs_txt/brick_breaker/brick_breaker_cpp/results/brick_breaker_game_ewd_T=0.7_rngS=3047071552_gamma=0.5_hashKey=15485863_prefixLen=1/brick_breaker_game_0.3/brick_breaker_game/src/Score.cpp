#include "Score.h"

// Constructor implementation
Score::Score()
    : points_(0) {}

// Get the current score
int Score::getPoints() const {
    return points_;
}

// Update the score
void Score::update(int points) {
    points_ += points;
}