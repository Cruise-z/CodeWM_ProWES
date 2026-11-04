#include "Snake.h"
#include <stdexcept>

Snake::Snake() : body_({Position(5, 5)}), direction_(0, 0) {}

void Snake::move(int dx, int dy) {
    // Update direction
    direction_.x = dx;
    direction_.y = dy;
    
    // Calculate new head position
    Position newHead = body_.front();
    newHead.x += dx;
    newHead.y += dy;
    
    // Insert new head at the beginning
    body_.insert(body_.begin(), newHead);
    
    // Remove tail (last segment)
    body_.pop_back();
}

void Snake::grow() {
    // Get the position of the tail
    Position tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

Position Snake::getHeadPosition() const {
    return body_.front();
}

size_t Snake::getLength() const {
    return body_.size();
}

void Snake::setPosition(int x, int y) {
    body_.clear();
    body_.push_back(Position(x, y));
}