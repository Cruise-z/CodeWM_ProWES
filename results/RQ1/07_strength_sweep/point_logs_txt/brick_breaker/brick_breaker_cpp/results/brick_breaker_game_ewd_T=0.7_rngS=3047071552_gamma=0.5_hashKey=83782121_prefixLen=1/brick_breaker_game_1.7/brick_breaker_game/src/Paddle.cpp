#include "Paddle.h"

Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

void Paddle::move_left() {
    x_ -= 5;  // Move left by 5 units
}

void Paddle::move_right() {
    x_ += 5;  // Move right by 5 units
}

int Paddle::get_x() const {
    return x_;
}

int Paddle::get_y() const {
    return y_;
}

int Paddle::get_width() const {
    return width_;
}

int Paddle::get_height() const {
    return height_;
}

void Paddle::set_x(int x) {
    x_ = x;
}

void Paddle::set_y(int y) {
    y_ = y;
}