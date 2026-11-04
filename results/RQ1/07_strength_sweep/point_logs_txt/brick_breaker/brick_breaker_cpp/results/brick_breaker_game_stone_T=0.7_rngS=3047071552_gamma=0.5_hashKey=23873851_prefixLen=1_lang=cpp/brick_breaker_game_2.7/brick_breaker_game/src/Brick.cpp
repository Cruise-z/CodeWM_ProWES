#include "Brick.h"

// Constructor implementation with default values
Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), alive_(true) {}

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
void Brick::setX(int x) {
    x_ = x;
}

void Brick::setY(int y) {
    y_ = y;
}

// Position setter implementation
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Destroy the brick by setting its alive status to false
void Brick::destroy() {
    alive_ = false;
}