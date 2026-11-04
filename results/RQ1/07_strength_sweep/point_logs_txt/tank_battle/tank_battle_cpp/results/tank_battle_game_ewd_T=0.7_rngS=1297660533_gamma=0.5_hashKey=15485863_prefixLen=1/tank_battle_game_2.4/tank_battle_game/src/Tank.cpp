#include "Tank.h"

Tank::Tank() : x_(0), y_(0) {}

Tank::Tank(int x, int y) : x_(x), y_(y) {}

void Tank::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

int Tank::get_x() const {
    return x_;
}

int Tank::get_y() const {
    return y_;
}