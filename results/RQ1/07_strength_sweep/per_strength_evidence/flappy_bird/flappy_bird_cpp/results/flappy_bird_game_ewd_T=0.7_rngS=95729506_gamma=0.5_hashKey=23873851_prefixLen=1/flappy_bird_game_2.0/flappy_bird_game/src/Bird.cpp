#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(300.0f), velocity_(0.0f) {}

// Destructor implementation
Bird::~Bird() = default;

// Flap method implementation
void Bird::flap() {
    velocity_ = kLift;
}

// Fall method implementation
void Bird::fall() {
    velocity_ += kGravity;
    position_ += velocity_;
}

// GetPosition method implementation
float Bird::GetPosition() const {
    return position_;
}