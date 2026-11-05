#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y, float width, float height)
    : x(x), y(y), width(width), height(height), alive(true) {}

// Destroy the brick by marking it as dead
void Brick::destroy() {
    alive = false;
}

// Check if the brick is still alive
bool Brick::isAlive() const {
    return alive;
}

// Get the current x position of the brick
float Brick::getX() const {
    return x;
}

// Get the current y position of the brick
float Brick::getY() const {
    return y;
}

// Get the width of the brick
float Brick::getWidth() const {
    return width;
}

// Get the height of the brick
float Brick::getHeight() const {
    return height;
}

// Set the position of the brick
void Brick::setPosition(float x, float y) {
    this->x = x;
    this->y = y;
}