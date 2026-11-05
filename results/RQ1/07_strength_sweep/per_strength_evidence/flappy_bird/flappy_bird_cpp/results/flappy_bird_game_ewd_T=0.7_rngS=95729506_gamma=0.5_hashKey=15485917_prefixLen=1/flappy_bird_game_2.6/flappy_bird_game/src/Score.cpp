#include "Score.h"

// Constructor implementation
Score::Score() 
    : points(0) {}

// Update method implementation
void Score::update() {
    // Increment the score by 1 point
    points += 1;
}

// Get points implementation
int Score::get_points() const {
    return points;
}