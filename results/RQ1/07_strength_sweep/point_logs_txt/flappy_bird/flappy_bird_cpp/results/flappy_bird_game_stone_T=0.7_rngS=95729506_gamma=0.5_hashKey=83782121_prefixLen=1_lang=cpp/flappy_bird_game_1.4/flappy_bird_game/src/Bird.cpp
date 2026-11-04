#include "Bird.h"

// Constructor initializes bird properties
Bird::Bird() 
    : position_y_(300.0f),  // Default starting Y position
      velocity_y_(0.0f) {     // Default initial velocity
}

// Flap method increases the bird's upward velocity
void Bird::flap() {
    velocity_y_ = -8.0f;  // Positive velocity means upward movement
}

// Fall method applies gravity to the bird
void Bird::fall() {
    velocity_y_ += 0.5f;  // Gravity constant
    position_y_ += velocity_y_;  // Update position based on velocity
}

// Get the current Y position of the bird
float Bird::getPosition() const {
    return position_y_;
}

// Get the current vertical velocity of the bird
float Bird::getVelocity() const {
    return velocity_y_;
}