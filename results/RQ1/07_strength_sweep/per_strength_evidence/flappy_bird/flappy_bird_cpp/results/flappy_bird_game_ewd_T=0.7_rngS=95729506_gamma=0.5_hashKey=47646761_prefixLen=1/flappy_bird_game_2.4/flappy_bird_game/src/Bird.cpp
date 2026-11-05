#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(0) {}

// Flap method implementation
void Bird::flap() {
    position_ += 1;  // Bird flies upward when flapping
}

// Fall method implementation
void Bird::fall() {
    position_ -= 1;  // Bird falls downward due to gravity
}

// Get position method implementation
int Bird::get_position() const {
    return position_;
}