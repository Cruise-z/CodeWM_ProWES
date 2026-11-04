#include "Score.h"

// Constructor implementation
Score::Score() : points(0) {}

// Update method implementation
void Score::update() {
    points++;
}

// Get points method implementation
int Score::get_points() const {
    return points;
}