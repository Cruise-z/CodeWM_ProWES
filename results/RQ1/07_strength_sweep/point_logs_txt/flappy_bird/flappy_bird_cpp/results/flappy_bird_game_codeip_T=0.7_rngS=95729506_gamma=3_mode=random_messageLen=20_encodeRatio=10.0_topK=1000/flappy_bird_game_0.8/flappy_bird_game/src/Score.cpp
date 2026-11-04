#include "Score.h"

// Constructor implementation
Score::Score() : points(0) {}

// Update method implementation
void Score::update() {
    // Increment the score by 1
    points++;
}

// Get score getter
int Score::getScore() const {
    return points;
}