#include "Brick.h"

// Constructor implementation
Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), alive_(true) {}

// Destroy the brick by marking it as dead
void Brick::destroy() {
    alive_ = false;
}

// Check if the brick is still alive
bool Brick::isAlive() const {
    return alive_;
}

// Set the position of the brick
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Get the current X position of the brick
int Brick::getX() const {
    return x_;
}

// Get the current Y position of the brick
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