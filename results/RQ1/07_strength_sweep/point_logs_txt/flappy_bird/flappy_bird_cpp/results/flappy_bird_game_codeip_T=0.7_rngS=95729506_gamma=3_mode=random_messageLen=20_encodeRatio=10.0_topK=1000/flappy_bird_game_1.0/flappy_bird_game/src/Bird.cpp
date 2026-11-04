#include "Bird.h"

// Constructor implementation
Bird::Bird() 
    : position_(0.0f)
    , velocity_(0.0f) {}

// Flap action implementation
void Bird::flap() {
    // When bird flaps, it gains upward velocity
    velocity_ = -5.0f;  // Adjust this value to control flap strength
}

// Fall action implementation
void Bird::fall() {
    // Apply gravity to make bird fall
    velocity_ += 0.5f;  // Adjust this value to control gravity strength
    position_ += velocity_;  // Update position based on velocity
}

// Get current position
float Bird::get_position() const {
    return position_;
}

// Get current velocity
float Bird::get_velocity() const {
    return velocity_;
}