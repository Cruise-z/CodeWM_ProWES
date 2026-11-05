#include "Snake.h"
#include <algorithm>

Snake::Snake() : head_(10, 10) {
    // Initialize snake with a single segment at the head position
    body_.push_back(head_);
}

void Snake::move(int dx, int dy) {
    // Calculate new head position
    int new_x = head_.first + dx;
    int new_y = head_.second + dy;
    
    // Update head position
    head_ = std::make_pair(new_x, new_y);
    
    // Insert new head at the beginning of body
    body_.insert(body_.begin(), head_);
    
    // Remove tail segment (if not growing)
    if (body_.size() > 1) {
        body_.pop_back();
    }
}

void Snake::grow() {
    // Simply add a new segment at the tail position
    // The tail position is the last element in the body vector
    if (!body_.empty()) {
        body_.push_back(body_.back());
    }
}

std::pair<int, int> Snake::getPosition() const {
    return head_;
}

void Snake::setPosition(int x, int y) {
    head_ = std::make_pair(x, y);
    // Update body to reflect new head position
    if (!body_.empty()) {
        body_[0] = head_;
    }
}

bool Snake::collidesWithSelf() const {
    // Check if head collides with any body segment except the head itself
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head_ == body_[i]) {
            return true;
        }
    }
    return false;
}