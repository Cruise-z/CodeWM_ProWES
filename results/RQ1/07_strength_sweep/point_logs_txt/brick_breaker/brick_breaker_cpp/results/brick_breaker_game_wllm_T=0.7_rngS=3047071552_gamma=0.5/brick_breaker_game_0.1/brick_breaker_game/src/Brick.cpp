#include "Brick.h"

// Constructor implementation
Brick::Brick()
    : x_(0.0f), y_(0.0f), width_(20.0f), height_(10.0f), alive_(true) {}

// Destroy the brick
void Brick::destroy() {
    alive_ = false;
}

// Check if the brick is alive
bool Brick::isAlive() const {
    return alive_;
}

// Set the position of the brick
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the x coordinate of the brick
float Brick::getX() const {
    return x_;
}

// Get the y coordinate of the brick
float Brick::getY() const {
    return y_;
}

// Get the width of the brick
float Brick::getWidth() const {
    return width_;
}

// Get the height of the brick
float Brick::getHeight() const {
    return height_;
}