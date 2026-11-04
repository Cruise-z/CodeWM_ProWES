#include "Bird.h"

// Constructor implementation
Bird::Bird(float x, float y) 
    : x_(x), y_(y), velocity_(0.0f) {}

// Flap method implementation - increases upward velocity
void Bird::flap() {
    velocity_ = -8.0f;  // Upward velocity when flapping
}

// Fall method implementation - applies gravity to update position
void Bird::fall() {
    velocity_ += 0.5f;  // Gravity acceleration
    y_ += velocity_;    // Update position based on velocity
}

// Getter for x position
float Bird::getX() const {
    return x_;
}

// Getter for y position
float Bird::getY() const {
    return y_;
}

// Getter for velocity
float Bird::getVelocity() const {
    return velocity_;
}