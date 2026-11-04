#include "Bird.h"

Bird::Bird()
    : is_flapping_(false),
      position_y_(300.0f),
      velocity_y_(0.0f) {}

Bird::~Bird() = default;

void Bird::flap() {
    is_flapping_ = true;
    velocity_y_ = -8.0f;  // Jump upward
}

void Bird::fall() {
    is_flapping_ = false;
    velocity_y_ += 0.5f;  // Gravity
    position_y_ += velocity_y_;
}