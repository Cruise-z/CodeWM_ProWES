#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(0.0f) {}

// Flap method implementation
void Bird::flap() {
    // When bird flaps, it moves upward by a fixed amount
    position_ += 50.0f;
}

// Fall method implementation
void Bird::fall() {
    // When bird falls, it moves downward by a fixed amount
    position_ -= 30.0f;
}

// Get position method implementation
float Bird::get_position() const {
    return position_;
}