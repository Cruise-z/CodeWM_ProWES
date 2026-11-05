#include "Bird.h"

Bird::Bird()
    : is_flapping_(false),
      position_y_(300.0f),
      velocity_y_(0.0f) {}

Bird::~Bird() = default;

void Bird::flap() {
    // When bird flaps, it gets an upward velocity
    velocity_y_ = -8.0f;
    is_flapping_ = true;
}

void Bird::fall() {
    // Apply gravity to make the bird fall
    velocity_y_ += 0.5f;
    position_y_ += velocity_y_;
    
    // Reset flapping state
    is_flapping_ = false;
}