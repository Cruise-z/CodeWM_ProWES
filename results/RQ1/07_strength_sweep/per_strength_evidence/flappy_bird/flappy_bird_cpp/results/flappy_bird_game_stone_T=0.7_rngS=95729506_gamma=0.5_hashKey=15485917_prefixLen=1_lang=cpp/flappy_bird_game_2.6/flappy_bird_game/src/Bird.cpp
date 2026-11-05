#include "Bird.h"

// Constructor implementation
Bird::Bird() 
    : y_position_(0.0f), 
      velocity_(0.0f) {}

// Implement flap action - increase upward velocity
void Bird::flap() {
    velocity_ = -5.0f;  // Positive velocity means going up
}

// Implement falling physics - apply gravity
void Bird::fall() {
    velocity_ += 0.5f;  // Gravity acceleration
    y_position_ += velocity_;  // Update position based on velocity
}

// Getter for y position
float Bird::get_y_position() const {
    return y_position_;
}