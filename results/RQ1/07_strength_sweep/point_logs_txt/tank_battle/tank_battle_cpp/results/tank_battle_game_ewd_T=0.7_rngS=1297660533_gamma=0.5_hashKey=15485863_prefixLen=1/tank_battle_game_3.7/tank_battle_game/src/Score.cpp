#include "Score.h"

// Constructor for Score
Score::Score() : points(0) {}

// Destructor for Score
Score::~Score() {}

// Update method for Score
void Score::update() {
    // Increment the score by 1 point
    points++;
}

// Get points method for Score
int Score::get_points() const {
    // Return the current score
    return points;
}