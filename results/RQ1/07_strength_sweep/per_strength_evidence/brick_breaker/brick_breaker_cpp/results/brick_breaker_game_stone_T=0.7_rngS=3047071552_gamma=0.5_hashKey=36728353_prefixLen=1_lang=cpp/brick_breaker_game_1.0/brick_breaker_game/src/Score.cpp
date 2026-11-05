#include "Score.h"

// Constructs a new Score object with initial points set to 0
Score::Score() : points_(0) {}

// Updates the score by adding the specified points
void Score::update(int points) {
    points_ += points;
}

// Gets the current score
int Score::getPoints() const {
    return points_;
}