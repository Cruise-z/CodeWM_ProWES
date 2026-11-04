#include "Brick.h"

// Constructor with default values
Brick::Brick(float x, float y, float width, float height, bool alive)
    : x_(x), y_(y), width_(width), height_(height), alive_(alive) {}

// Destroy the brick
void Brick::destroy() {
    alive_ = false;
}

// Check if the brick is alive
bool Brick::isAlive() const {
    return alive_;
}

// Getters for brick properties
float Brick::getX() const {
    return x_;
}

float Brick::getY() const {
    return y_;
}

float Brick::getWidth() const {
    return width_;
}

float Brick::getHeight() const {
    return height_;
}