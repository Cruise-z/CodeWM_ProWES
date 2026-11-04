#include "Brick.h"

// Default values initialization
const float Brick::kDefaultX = 50.0f;
const float Brick::kDefaultY = 50.0f;
const float Brick::kDefaultWidth = 80.0f;
const float Brick::kDefaultHeight = 30.0f;

// Constructor implementation
Brick::Brick()
    : x_(kDefaultX),
      y_(kDefaultY),
      width_(kDefaultWidth),
      height_(kDefaultHeight),
      destroyed_(false) {}

// Destructor implementation
Brick::~Brick() = default;

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Set the brick's position
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the brick's current x-position
float Brick::getX() const {
    return x_;
}

// Get the brick's current y-position
float Brick::getY() const {
    return y_;
}

// Get the brick's width
float Brick::getWidth() const {
    return width_;
}

// Get the brick's height
float Brick::getHeight() const {
    return height_;
}

// Set the brick's width
void Brick::setWidth(float width) {
    width_ = width;
}

// Set the brick's height
void Brick::setHeight(float height) {
    height_ = height;
}