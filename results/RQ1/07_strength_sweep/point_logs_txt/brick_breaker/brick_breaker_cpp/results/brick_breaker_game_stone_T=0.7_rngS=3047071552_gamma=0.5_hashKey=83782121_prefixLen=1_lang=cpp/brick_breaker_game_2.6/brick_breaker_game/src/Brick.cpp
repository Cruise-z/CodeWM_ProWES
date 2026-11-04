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

// Get the current x position
int Brick::getX() const {
    return x_;
}

// Get the current y position
int Brick::getY() const {
    return y_;
}

// Get the brick width
int Brick::getWidth() const {
    return width_;
}

// Get the brick height
int Brick::getHeight() const {
    return height_;
}