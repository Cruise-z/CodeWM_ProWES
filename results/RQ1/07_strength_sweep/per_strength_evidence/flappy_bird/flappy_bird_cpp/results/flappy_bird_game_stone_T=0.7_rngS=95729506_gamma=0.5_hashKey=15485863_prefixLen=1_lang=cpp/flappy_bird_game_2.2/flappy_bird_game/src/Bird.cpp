#include "Bird.h"

// Constructor initializes the bird's position and velocity
Bird::Bird() : position_(300.0f), velocity_(0.0f) {}

// Makes the bird flap, increasing its upward velocity
void Bird::flap() {
    velocity_ = -8.0f;  // Set upward velocity
}

// Applies gravity to the bird, making it fall
void Bird::fall() {
    velocity_ += 0.5f;  // Gravity acceleration
    position_ += velocity_;  // Update position based on velocity
}

// Returns the current position of the bird
float Bird::getPosition() const {
    return position_;
}

// Returns the current velocity of the bird
float Bird::getVelocity() const {
    return velocity_;
}