#include "Brick.h"

Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

void Brick::destroy() {
    destroyed_ = true;
}

bool Brick::is_destroyed() const {
    return destroyed_;
}

int Brick::get_x() const {
    return x_;
}

int Brick::get_y() const {
    return y_;
}

int Brick::get_width() const {
    return width_;
}

int Brick::get_height() const {
    return height_;
}

void Brick::set_x(int x) {
    x_ = x;
}

void Brick::set_y(int y) {
    y_ = y;
}