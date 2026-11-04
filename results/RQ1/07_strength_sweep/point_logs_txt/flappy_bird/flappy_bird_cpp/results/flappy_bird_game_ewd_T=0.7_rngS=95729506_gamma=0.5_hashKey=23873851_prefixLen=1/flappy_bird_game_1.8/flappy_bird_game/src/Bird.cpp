#include "Bird.h"

// Constructor implementation
Bird::Bird() 
    : position_(300.0f),  // Default starting position
      velocity_(0.0f) {}    // Default initial velocity

// Destructor implementation
Bird::~Bird() = default;

// Flap method implementation - makes the bird jump upward
void Bird::flap() {
    velocity_ = -8.0f;  // Negative velocity means upward movement
}

// Fall method implementation - applies gravity to the bird
void Bird::fall() {
    velocity_ += 0.5f;  // Gravity acceleration
    position_ += velocity_;  // Update position based on velocity
}

// GetPosition method implementation - returns current bird position
float Bird::GetPosition() const {
    return position_;
}