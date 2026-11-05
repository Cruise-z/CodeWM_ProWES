#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y, float w, float h)
    : position(x, y), width(w), height(h), destroyed(false) {}

// Destroy the brick
void Brick::destroy() {
    destroyed = true;
}

// Set the position of the brick
void Brick::setPosition(float x, float y) {
    position.first = x;
    position.second = y;
}

// Get the current position of the brick
std::pair<float, float> Brick::getPosition() const {
    return position;
}

// Get the width of the brick
float Brick::getWidth() const {
    return width;
}

// Get the height of the brick
float Brick::getHeight() const {
    return height;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed;
}