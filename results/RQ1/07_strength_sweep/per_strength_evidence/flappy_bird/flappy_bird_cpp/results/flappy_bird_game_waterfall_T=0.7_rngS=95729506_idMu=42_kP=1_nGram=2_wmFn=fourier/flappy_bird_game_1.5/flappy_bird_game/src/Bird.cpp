#include "Bird.h"

// Constructor implementation
Bird::Bird(float x, float y) 
    : x_(x), y_(y), velocity_(0.0f) {}

// Flap method implementation
void Bird::flap() {
    // When bird flaps, it gains upward velocity
    velocity_ = -8.0f;  // Adjust this value to change flap strength
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5f;  // Adjust this value to change gravity strength
    
    // Update bird's Y position based on velocity
    y_ += velocity_;
}

// Get X position
float Bird::getX() const {
    return x_;
}

// Get Y position
float Bird::getY() const {
    return y_;
}

// Get velocity
float Bird::getVelocity() const {
    return velocity_;
}