#include "Score.h"

// Constructor initializes score to zero
Score::Score(int points)
    : points_(points) {}

// Update the score by adding the specified points
void Score::update(int points) {
    points_ += points;
}

// Get the current score
int Score::getPoints() const {
    return points_;
}