#include "Ball.h"

// Constructor implementation with default values
Ball::Ball(int x, int y, int dx, int dy, int width, int height)
    : x_(x),
      y_(y),
      dx_(dx),
      dy_(dy),
      width_(width),
      height_(height) {}

// Getter implementations
int Ball::getX() const {
    return x_;
}

int Ball::getY() const {
    return y_;
}

int Ball::getDX() const {
    return dx_;
}

int Ball::getDY() const {
    return dy_;
}

int Ball::getWidth() const {
    return width_;
}

int Ball::getHeight() const {
    return height_;
}

// Setter implementations
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(int dx, int dy) {
    dx_ = dx;
    dy_ = dy;
}

// Movement logic implementation
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}