#include "Brick.h"

// Constructor with default values
Brick::Brick(int x, int y, int width, int height, bool destroyed)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      destroyed_(destroyed) {}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Getters for brick position
int Brick::getX() const {
    return x_;
}

int Brick::getY() const {
    return y_;
}

// Getters for brick dimensions
int Brick::getWidth() const {
    return width_;
}

int Brick::getHeight() const {
    return height_;
}