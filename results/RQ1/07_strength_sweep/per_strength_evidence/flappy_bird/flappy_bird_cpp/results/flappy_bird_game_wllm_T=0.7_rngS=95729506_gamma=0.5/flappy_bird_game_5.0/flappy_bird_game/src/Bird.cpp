#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(0) {}

// Destructor implementation
Bird::~Bird() = default;

// Flap method implementation
void Bird::flap() {
    position_ += 10;  // Bird moves up when flapping
}

// Fall method implementation
void Bird::fall() {
    position_ -= 5;  // Bird moves down when falling
    if (position_ < 0) {
        position_ = 0;  // Bird cannot go below ground level
    }
}

// GetPosition method implementation
int Bird::GetPosition() const {
    return position_;
}