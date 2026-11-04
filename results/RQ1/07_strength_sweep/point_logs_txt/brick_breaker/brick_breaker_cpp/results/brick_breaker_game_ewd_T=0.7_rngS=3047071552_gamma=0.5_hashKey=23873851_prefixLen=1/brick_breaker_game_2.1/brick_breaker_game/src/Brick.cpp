#include "Brick.h"

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Get the current x position of the brick
float Brick::getX() const {
    return x_;
}

// Get the current y position of the brick
float Brick::getY() const {
    return y_;
}

// Set the x position of the brick
void Brick::setX(float x) {
    x_ = x;
}

// Set the y position of the brick
void Brick::setY(float y) {
    y_ = y;
}

// Get the width of the brick
float Brick::getWidth() const {
    return width_;
}

// Get the height of the brick
float Brick::getHeight() const {
    return height_;
}

// Set the width of the brick
void Brick::setWidth(float width) {
    width_ = width;
}

// Set the height of the brick
void Brick::setHeight(float height) {
    height_ = height;
}