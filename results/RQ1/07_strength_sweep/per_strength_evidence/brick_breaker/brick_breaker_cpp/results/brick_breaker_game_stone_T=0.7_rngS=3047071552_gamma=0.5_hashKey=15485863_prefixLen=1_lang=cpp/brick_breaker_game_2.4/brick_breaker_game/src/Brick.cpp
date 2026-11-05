#include "Brick.h"

// Constructor implementation
Brick::Brick(double x, double y, double width, double height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Getters
double Brick::getX() const {
    return x_;
}

double Brick::getY() const {
    return y_;
}

double Brick::getWidth() const {
    return width_;
}

double Brick::getHeight() const {
    return height_;
}

bool Brick::isDestroyed() const {
    return destroyed_;
}

// Setters
void Brick::setX(double x) {
    x_ = x;
}

void Brick::setY(double y) {
    y_ = y;
}

void Brick::setWidth(double width) {
    width_ = width;
}

void Brick::setHeight(double height) {
    height_ = height;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Reset the brick to its initial state
void Brick::reset() {
    destroyed_ = false;
}