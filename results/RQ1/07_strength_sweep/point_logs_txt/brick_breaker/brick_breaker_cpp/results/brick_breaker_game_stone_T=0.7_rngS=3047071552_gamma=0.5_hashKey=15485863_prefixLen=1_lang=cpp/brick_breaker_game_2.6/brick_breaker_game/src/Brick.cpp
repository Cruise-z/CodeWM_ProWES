#include "Brick.h"

// Constructor implementation
Brick::Brick(double x, double y, double width, double height, bool destroyed)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(destroyed) {}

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

void Brick::setDestroyed(bool destroyed) {
    destroyed_ = destroyed;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Reset the brick to its original state
void Brick::reset(double x, double y) {
    x_ = x;
    y_ = y;
    destroyed_ = false;
}