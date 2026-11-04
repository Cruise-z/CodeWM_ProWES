#include "Snake.h"
#include <stdexcept>

Snake::Snake()
    : body_{{0, 0}},  // Initialize snake with one segment at origin
      direction_{0, 1} {  // Default direction: up
}

size_t Snake::getLength() const {
    return body_.size();
}

Position Snake::getHeadPosition() const {
    if (body_.empty()) {
        throw std::runtime_error("Snake has no body segments");
    }
    return body_.front();
}

void Snake::move() {
    if (body_.empty()) {
        return;
    }
    
    // Calculate new head position based on current direction
    Position new_head = body_.front();
    new_head.x += direction_.x;
    new_head.y += direction_.y;
    
    // Insert new head at the beginning
    body_.insert(body_.begin(), new_head);
    
    // Remove tail (last element)
    body_.pop_back();
}

void Snake::move(const Position& new_position) {
    // Insert new head at the beginning
    body_.insert(body_.begin(), new_position);
    
    // Remove tail (last element)
    body_.pop_back();
}

void Snake::grow() {
    // Add a new segment at the tail position
    if (!body_.empty()) {
        body_.push_back(body_.back());
    } else {
        // If snake is empty, initialize with one segment
        body_.push_back({0, 0});
    }
}

void Snake::setDirection(const Position& direction) {
    // Prevent 180-degree turns (can't reverse direction)
    if (direction.x != -direction_.x || direction.y != -direction_.y) {
        direction_ = direction;
    }
}

Position Snake::getDirection() const {
    return direction_;
}

bool Snake::checkSelfCollision() const {
    if (body_.size() < 2) {
        return false;
    }
    
    Position head = body_.front();
    // Check if head collides with any body segment except the tail
    for (size_t i = 1; i < body_.size() - 1; ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    
    return false;
}

void Snake::clear() {
    body_.clear();
}