#include "Score.h"

// Constructor implementation
Score::Score() : points_(0) {}

// Update method implementation
void Score::update() {
    points_++;
}

// Get points getter
int Score::get_points() const {
    return points_;
}