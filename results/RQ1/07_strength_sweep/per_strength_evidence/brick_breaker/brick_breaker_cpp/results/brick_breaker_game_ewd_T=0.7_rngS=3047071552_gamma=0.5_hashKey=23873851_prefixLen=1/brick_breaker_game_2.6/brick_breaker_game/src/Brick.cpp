#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), alive_(true) {}

// Destroy the brick by marking it as not alive
void Brick::destroy() {
    alive_ = false;
}

// Check if the brick is still alive
bool Brick::isAlive() const {
    return alive_;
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