#include "Brick.h"

// Constructor implementation
Brick::Brick(double x, double y, double width, double height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Set the position of the brick
void Brick::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

// Set the size of the brick
void Brick::setSize(double width, double height) {
    width_ = width;
    height_ = height;
}

// Get the x coordinate of the brick
double Brick::getX() const {
    return x_;
}

// Get the y coordinate of the brick
double Brick::getY() const {
    return y_;
}

// Get the width of the brick
double Brick::getWidth() const {
    return width_;
}

// Get the height of the brick
double Brick::getHeight() const {
    return height_;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}