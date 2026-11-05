#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Destroy the brick by marking it as destroyed
void Brick::destroy() {
    destroyed_ = true;
}

// Check if the brick has been destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Get the current x position of the brick
float Brick::getX() const {
    return x_;
}

// Get the current y position of the brick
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

// Set the x position of the brick
void Brick::setX(float x) {
    x_ = x;
}

// Set the y position of the brick
void Brick::setY(float y) {
    y_ = y;
}