#include "Bird.h"

// Constructor implementation
Bird::Bird(float x, float y) 
    : x_(x), y_(y), velocity_(0.0f) {}

// Flap method implementation
void Bird::flap() {
    // Apply upward velocity when flapping
    velocity_ = -8.0f;  // Negative velocity means upward movement
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5f;  // Gravity acceleration
    
    // Update bird's y position based on velocity
    y_ += velocity_;
}

// Get x position
float Bird::getX() const {
    return x_;
}

// Get y position
float Bird::getY() const {
    return y_;
}

// Get velocity
float Bird::getVelocity() const {
    return velocity_;
}