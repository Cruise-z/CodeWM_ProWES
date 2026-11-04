#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(0.0f) {}

// Flap action implementation
void Bird::flap() {
    // When bird flaps, it moves upward
    position_ += 5.0f;
}

// Fall action implementation
void Bird::fall() {
    // When bird falls, it moves downward
    position_ -= 3.0f;
}

// Get current position
float Bird::get_position() const {
    return position_;
}