#include "Bird.h"

// Constructor implementation
Bird::Bird(float x, float y) 
    : x_(x), y_(y), velocity_(0.0f) {}

// Flap method implementation
void Bird::flap() {
    // Apply upward velocity when flapping
    velocity_ = -8.0f;
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5f;
    
    // Update the bird's position based on velocity
    y_ += velocity_;
}

// Get X coordinate
float Bird::getX() const {
    return x_;
}

// Get Y coordinate
float Bird::getY() const {
    return y_;
}

// Get velocity
float Bird::getVelocity() const {
    return velocity_;
}