#include "Brick.h"

// Constructor implementation with default values
Brick::Brick(int x, int y, int width, int height, bool alive)
    : x_(x), y_(y), width_(width), height_(height), alive_(alive) {}

// Getter implementations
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

bool Brick::isAlive() const {
    return alive_;
}

// Setter implementations
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

void Brick::setDimensions(int width, int height) {
    width_ = width;
    height_ = height;
}

void Brick::setAlive(bool alive) {
    alive_ = alive;
}

// Brick destruction logic implementation
void Brick::destroy() {
    alive_ = false;
}