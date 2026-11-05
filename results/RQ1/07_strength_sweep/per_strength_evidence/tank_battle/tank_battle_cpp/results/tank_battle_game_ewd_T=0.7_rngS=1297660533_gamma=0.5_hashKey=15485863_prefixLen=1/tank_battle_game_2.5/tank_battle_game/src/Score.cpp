#include "Score.h"

// Constructor initializes the score to zero
Score::Score() : points(0) {}

// Destructor cleans up the score
Score::~Score() {}

// Update method increments the score
void Score::update() {
    points++;
}

// Get points method returns the current score
int Score::get_points() const {
    return points;
}