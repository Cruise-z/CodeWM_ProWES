#include "Brick.h"

// Constructor implementation
Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Set the position of the brick
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Set the size of the brick
void Brick::setSize(int width, int height) {
    width_ = width;
    height_ = height;
}

// Get the x coordinate of the brick
int Brick::getX() const {
    return x_;
}

// Get the y coordinate of the brick
int Brick::getY() const {
    return y_;
}

// Get the width of the brick
int Brick::getWidth() const {
    return width_;
}

// Get the height of the brick
int Brick::getHeight() const {
    return height_;
}