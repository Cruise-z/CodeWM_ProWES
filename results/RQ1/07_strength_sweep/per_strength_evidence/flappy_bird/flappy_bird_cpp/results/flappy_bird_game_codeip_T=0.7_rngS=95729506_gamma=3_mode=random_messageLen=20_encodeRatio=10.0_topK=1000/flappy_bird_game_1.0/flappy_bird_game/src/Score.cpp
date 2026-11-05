#include "Score.h"

// Constructor implementation
Score::Score() 
    : points_(0) {}

// Update score implementation
void Score::update() {
    points_++;
}

// Get current points
int Score::get_points() const {
    return points_;
}