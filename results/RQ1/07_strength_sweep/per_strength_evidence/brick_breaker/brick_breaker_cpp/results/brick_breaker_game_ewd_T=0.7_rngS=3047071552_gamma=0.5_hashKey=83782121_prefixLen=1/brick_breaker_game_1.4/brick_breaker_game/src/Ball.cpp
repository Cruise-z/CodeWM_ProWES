#include "Ball.h"

Ball::Ball(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

int Ball::get_x() const {
    return x_;
}

int Ball::get_y() const {
    return y_;
}