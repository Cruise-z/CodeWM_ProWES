#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y) 
    : x_(x), y_(y), width_(20.0f), height_(10.0f), active_(true) {}

// Destructor implementation
Brick::~Brick() = default;

// Get the current position of the brick
Brick::Position Brick::getPosition() const {
    return {x_, y_};
}

// Get the dimensions of the brick
Brick::Dimensions Brick::getDimensions() const {
    return {width_, height_};
}

// Check if the brick is currently active
bool Brick::isActive() const {
    return active_;
}

// Destroy the brick
void Brick::destroy() {
    active_ = false;
}