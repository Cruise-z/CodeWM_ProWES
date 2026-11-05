#include "Paddle.h"

Paddle::Paddle(int x, int y, int width, int height, int speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

void Paddle::move_left() {
    x_ -= speed_;
}

void Paddle::move_right() {
    x_ += speed_;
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