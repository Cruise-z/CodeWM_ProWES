#include "Brick.h"

// Constructor implementation with default values
Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), alive_(true) {}

// Getter for x coordinate
int Brick::getX() const {
    return x_;
}

// Getter for y coordinate
int Brick::getY() const {
    return y_;
}

// Getter for width
int Brick::getWidth() const {
    return width_;
}

// Getter for height
int Brick::getHeight() const {
    return height_;
}

// Getter for alive status
bool Brick::isAlive() const {
    return alive_;
}

// Setter for position
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Destroy the brick by setting alive status to false
void Brick::destroy() {
    alive_ = false;
}