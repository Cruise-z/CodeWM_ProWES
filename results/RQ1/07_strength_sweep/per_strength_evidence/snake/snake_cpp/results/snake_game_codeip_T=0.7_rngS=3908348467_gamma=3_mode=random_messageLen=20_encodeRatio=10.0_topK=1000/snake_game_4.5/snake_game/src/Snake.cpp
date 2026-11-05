#include "Snake.h"
#include <stdexcept>

Snake::Snake()
    : body_{{0, 0}},
      direction_(Direction::RIGHT),
      head_(0, 0) {
}

void Snake::move(Direction dir) {
    // Update direction
    direction_ = dir;
    
    // Calculate new head position based on direction
    Position new_head = head_;
    switch (dir) {
        case Direction::UP:
            new_head.y -= 1;
            break;
        case Direction::DOWN:
            new_head.y += 1;
            break;
        case Direction::LEFT:
            new_head.x -= 1;
            break;
        case Direction::RIGHT:
            new_head.x += 1;
            break;
    }
    
    // Update head position
    head_ = new_head;
    
    // Add new head to body
    body_.insert(body_.begin(), head_);
}

void Snake::grow() {
    // Just add a new segment at the tail (we don't remove tail since we're growing)
    // In a real implementation, we might want to preserve the tail position
    // But for simplicity, we'll just extend the body
    body_.push_back(body_.back());
}

Position Snake::get_position() const {
    return head_;
}

void Snake::set_position(const Position& pos) {
    head_ = pos;
    body_.clear();
    body_.push_back(head_);
}

int Snake::get_length() const {
    return static_cast<int>(body_.size());
}