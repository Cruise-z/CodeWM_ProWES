#include "Score.h"

// Constructor for Score class
Score::Score() : points(0) {}

// Destructor for Score class
Score::~Score() = default;

// Update method to increment the score
void Score::update() {
    points++;
}

// Get the current points
int Score::get_points() const {
    return points;
}