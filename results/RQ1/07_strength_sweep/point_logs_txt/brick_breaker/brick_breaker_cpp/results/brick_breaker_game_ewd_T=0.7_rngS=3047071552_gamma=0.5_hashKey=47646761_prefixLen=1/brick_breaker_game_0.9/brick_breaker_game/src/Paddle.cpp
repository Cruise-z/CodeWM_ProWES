#include "Paddle.h"

// Constructor implementation with default values
Paddle::Paddle(int x, int y, int width, int height, int speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

// Getter implementations
int Paddle::x() const {
    return x_;
}

int Paddle::y() const {
    return y_;
}

int Paddle::width() const {
    return width_;
}

int Paddle::height() const {
    return height_;
}

int Paddle::speed() const {
    return speed_;
}

// Setter implementations
void Paddle::set_x(int x) {
    x_ = x;
}

void Paddle::set_y(int y) {
    y_ = y;
}

void Paddle::set_width(int width) {
    width_ = width;
}

void Paddle::set_height(int height) {
    height_ = height;
}

void Paddle::set_speed(int speed) {
    speed_ = speed;
}

// Move the paddle left
void Paddle::move_left() {
    x_ -= speed_;
}

// Move the paddle right
void Paddle::move_right() {
    x_ += speed_;
}

// Check if a point is inside the paddle
bool Paddle::contains(int x, int y) const {
    return (x >= x_ && x <= x_ + width_ && y >= y_ && y <= y_ + height_);
}