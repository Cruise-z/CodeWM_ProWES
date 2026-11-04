#include "Brick.h"

// Constructor implementation
Brick::Brick(int x, int y, int width, int height, bool destroyed)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(destroyed) {}

// Destroy the brick by marking it as destroyed
void Brick::destroy() {
    destroyed_ = true;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Get the current x position of the brick
int Brick::getX() const {
    return x_;
}

// Get the current y position of the brick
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