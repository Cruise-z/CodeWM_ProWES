#include "Bird.h"

// Constructor initializes bird properties
Bird::Bird() : y_position_(0.0f), velocity_(0.0f) {}

// Flap method increases the bird's velocity (upward force)
void Bird::flap() {
    velocity_ = -5.0f;  // Negative velocity means upward movement
}

// Fall method applies gravity to the bird
void Bird::fall() {
    velocity_ += 0.5f;  // Apply gravitational acceleration
    y_position_ += velocity_;  // Update position based on velocity
}

// Getter method for bird's Y position
float Bird::get_y_position() const {
    return y_position_;
}