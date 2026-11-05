#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y, float width, float height, bool destroyed)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(destroyed) {}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Getters for brick position
float Brick::getX() const {
    return x_;
}

float Brick::getY() const {
    return y_;
}

// Getters for brick dimensions
float Brick::getWidth() const {
    return width_;
}

float Brick::getHeight() const {
    return height_;
}

// Setters for brick position
void Brick::setX(float x) {
    x_ = x;
}

void Brick::setY(float y) {
    y_ = y;
}

// Setters for brick dimensions
void Brick::setWidth(float width) {
    width_ = width;
}

void Brick::setHeight(float height) {
    height_ = height;
}