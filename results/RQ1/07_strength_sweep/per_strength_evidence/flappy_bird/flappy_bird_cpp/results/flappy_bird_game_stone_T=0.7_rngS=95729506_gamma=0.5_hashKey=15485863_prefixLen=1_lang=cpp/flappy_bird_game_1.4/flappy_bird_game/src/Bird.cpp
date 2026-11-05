#include "Bird.h"

// Constructor implementation
Bird::Bird() : height_(300.0f), velocity_(0.0f) {}

// Flap method implementation
void Bird::flap() {
    // Apply upward velocity when flapping
    velocity_ = -8.0f;
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5f;
    
    // Update height based on velocity
    height_ += velocity_;
}

// GetHeight method implementation
float Bird::GetHeight() const {
    return height_;
}

// GetVelocity method implementation
float Bird::GetVelocity() const {
    return velocity_;
}