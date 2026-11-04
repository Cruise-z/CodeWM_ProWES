#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(300.0), velocity_(0.0) {}

// Flap method implementation
void Bird::flap() {
    // Apply an upward force by decreasing velocity
    velocity_ = -8.0;
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity by increasing velocity
    velocity_ += 0.5;
    
    // Update position based on velocity
    position_ += velocity_;
}

// GetPosition method implementation
double Bird::GetPosition() const {
    return position_;
}

// GetVelocity method implementation
double Bird::GetVelocity() const {
    return velocity_;
}