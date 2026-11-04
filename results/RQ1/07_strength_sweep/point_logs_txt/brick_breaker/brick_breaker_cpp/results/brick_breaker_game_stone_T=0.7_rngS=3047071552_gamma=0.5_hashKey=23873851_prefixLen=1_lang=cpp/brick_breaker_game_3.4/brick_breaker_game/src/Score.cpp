#include "Score.h"

// Constructor implementation
Score::Score() : points(0) {}

// Updates the score by adding the specified points
void Score::update(int points) {
    this->points += points;
}

// Gets the current score
int Score::getScore() const {
    return points;
}