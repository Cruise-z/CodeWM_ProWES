#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Getters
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

bool Brick::isDestroyed() const {
    return destroyed_;
}

// Setters
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Brick::setSize(float width, float height) {
    width_ = width;
    height_ = height;
}

// Brick destruction
void Brick::destroy() {
    destroyed_ = true;
}

// Reset brick to original state
void Brick::reset() {
    destroyed_ = false;
    x_ = 0.0f;
    y_ = 0.0f;
    width_ = 80.0f;
    height_ = 20.0f;
}