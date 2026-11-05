#include "Brick.h"

// Constructor implementation
Brick::Brick()
    : x_(0.0f), y_(0.0f), width_(0.0f), height_(0.0f), alive_(true) {}

// Destroy the brick
void Brick::destroy() {
    alive_ = false;
}

// Set the position of the brick
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the size of the brick
void Brick::setSize(float width, float height) {
    width_ = width;
    height_ = height;
}

// Get the X position of the brick
float Brick::getPositionX() const {
    return x_;
}

// Get the Y position of the brick
float Brick::getPositionY() const {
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

// Check if the brick is alive
bool Brick::isAlive() const {
    return alive_;
}