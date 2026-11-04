#include "Score.h"

// Constructor implementation
Score::Score() : points(0) {}

// Update the score by adding the specified points
void Score::update(int amount) {
    points += amount;
}

// Get the current score
int Score::getPoints() const {
    return points;
}