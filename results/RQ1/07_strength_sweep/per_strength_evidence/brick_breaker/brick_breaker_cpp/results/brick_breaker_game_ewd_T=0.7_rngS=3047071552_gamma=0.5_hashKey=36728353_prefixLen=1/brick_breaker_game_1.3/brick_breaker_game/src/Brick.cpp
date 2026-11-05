#include "Brick.h"

// Constructor implementation with default values
Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), alive_(true) {}

// Destroy the brick
void Brick::destroy() {
    alive_ = false;
}

// Check if the brick is alive
bool Brick::isAlive() const {
    return alive_;
}

// Getters
int Brick::getX() const {
    return x_;
}

int Brick::getY() const {
    return y_;
}

int Brick::getWidth() const {
    return width_;
}

int Brick::getHeight() const {
    return height_;
}

// Setters
void Brick::setX(int x) {
    x_ = x;
}

void Brick::setY(int y) {
    y_ = y;
}

void Brick::setWidth(int width) {
    width_ = width;
}

void Brick::setHeight(int height) {
    height_ = height;
}