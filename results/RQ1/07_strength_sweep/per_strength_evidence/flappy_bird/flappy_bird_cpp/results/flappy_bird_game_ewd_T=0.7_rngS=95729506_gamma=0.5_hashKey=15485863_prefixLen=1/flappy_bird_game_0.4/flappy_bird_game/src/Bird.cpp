#include "Bird.h"

// Constructor initializes bird properties
Bird::Bird() 
    : position_(200.0f),  // Default starting position
      velocity_(0.0f) {}    // Default zero velocity

// Make the bird flap upward
void Bird::flap() {
    // Apply upward velocity when flapping
    velocity_ = -8.0f;
}

// Apply gravity to make the bird fall
void Bird::fall() {
    // Apply gravity effect
    velocity_ += 0.5f;
    // Update position based on velocity
    position_ += velocity_;
}

// Get current bird position
float Bird::getPosition() const {
    return position_;
}

// Get current bird velocity
float Bird::getVelocity() const {
    return velocity_;
}