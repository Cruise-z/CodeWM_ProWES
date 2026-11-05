#include "Score.h"

// Constructor implementation initializes score to 0
Score::Score(int points)
    : points_(points) {}

// Get current points implementation
int Score::getPoints() const {
    return points_;
}

// Update score by adding points implementation
void Score::update(int points) {
    points_ += points;
}