#include "Score.h"

// Constructor implementation
Score::Score() 
    : points_(0) {}

// Implement score update - increment points
void Score::update() {
    points_ += 1;
}

// Getter for points
int Score::get_points() const {
    return points_;
}