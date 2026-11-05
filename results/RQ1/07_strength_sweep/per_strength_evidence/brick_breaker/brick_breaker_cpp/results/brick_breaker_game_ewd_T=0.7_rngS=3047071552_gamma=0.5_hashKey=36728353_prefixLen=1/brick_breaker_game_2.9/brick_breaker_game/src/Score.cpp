#include "Score.h"

// Constructor implementation
Score::Score() : points(0) {}

// Update method implementation
void Score::update(int amount) {
    points += amount;
}

// Get points method implementation
int Score::getPoints() const {
    return points;
}