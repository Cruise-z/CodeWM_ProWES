#include "Score.h"

// Constructor implementation
Score::Score() : points_(0) {}

// Update method implementation
void Score::update() {
    points_++;
}

// Get points method implementation
int Score::get_points() const {
    return points_;
}