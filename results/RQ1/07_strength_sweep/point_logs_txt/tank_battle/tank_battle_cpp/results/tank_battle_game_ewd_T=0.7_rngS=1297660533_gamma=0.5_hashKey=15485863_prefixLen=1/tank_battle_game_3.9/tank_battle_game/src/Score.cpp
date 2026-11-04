#include "Score.h"

// Constructor initializes the score to zero
Score::Score() : points(0) {}

// Destructor cleans up the score
Score::~Score() {}

// Update the score - this is a simple implementation that increments the score by 1
void Score::update() {
    points += 1;
}

// Get the current points
int Score::get_points() const {
    return points;
}