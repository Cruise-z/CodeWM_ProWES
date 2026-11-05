#include "Paddle.h"

Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height) {}

void Paddle::move_up() {
    y_ -= 10.0f;  // Move up by 10 units
}

void Paddle::move_down() {
    y_ += 10.0f;  // Move down by 10 units
}

float Paddle::get_x() const {
    return x_;
}

float Paddle::get_y() const {
    return y_;
}

float Paddle::get_width() const {
    return width_;
}

float Paddle::get_height() const {
    return height_;
}