#include "Brick.h"

// Constructor implementation
Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), alive_(true) {}

// Destroy the brick by setting its alive status to false
void Brick::destroy() {
    alive_ = false;
}

// Check if the brick is still alive
bool Brick::isAlive() const {
    return alive_;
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