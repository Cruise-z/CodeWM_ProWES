#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(300.0f), velocity_(0.0f) {}

// Implement flap method to make the bird jump upward
void Bird::flap() {
    // Apply an upward force by decreasing velocity
    velocity_ = -8.0f;
}

// Implement fall method to apply gravity
void Bird::fall() {
    // Apply gravity by increasing velocity
    velocity_ += 0.5f;
    
    // Update position based on velocity
    position_ += velocity_;
}

// Get the current position of the bird
float Bird::getPosition() const {
    return position_;
}