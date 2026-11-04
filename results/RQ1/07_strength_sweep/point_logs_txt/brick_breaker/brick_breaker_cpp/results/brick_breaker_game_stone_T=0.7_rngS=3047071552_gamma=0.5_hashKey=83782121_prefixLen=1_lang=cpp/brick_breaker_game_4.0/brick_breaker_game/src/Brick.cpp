#include "Brick.h"

// Constructor implementation
Brick::Brick(int x, int y, int width, int height, bool alive)
    : x_(x), y_(y), width_(width), height_(height), alive_(alive) {}

// Destroy the brick by marking it as dead
void Brick::destroy() {
    alive_ = false;
}

// Check if the brick is still alive
bool Brick::isAlive() const {
    return alive_;
}

// Get the current x position of the brick
int Brick::getX() const {
    return x_;
}

// Get the current y position of the brick
int Brick::getY() const {
    return y_;
}

// Get the width of the brick
int Brick::getWidth() const {
    return width_;
}

// Get the height of the brick
int Brick::getHeight() const {
    return height_;
}