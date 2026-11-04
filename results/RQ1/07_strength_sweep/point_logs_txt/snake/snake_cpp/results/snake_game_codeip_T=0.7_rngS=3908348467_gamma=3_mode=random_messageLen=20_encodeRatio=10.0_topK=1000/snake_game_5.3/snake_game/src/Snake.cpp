#include "Snake.h"
#include <stdexcept>

Snake::Snake(const Map& map)
    : head_{0, 0},
      body_{{0, 0}},
      direction_(Direction::RIGHT),
      map_(map) {
    // Initialize snake at center of the map
    int center_x = map.get_width() / 2;
    int center_y = map.get_height() / 2;
    head_ = {center_x, center_y};
    body_ = {{center_x, center_y}};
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
    
    // Add new head position to body
    body_.insert(body_.begin(), head_);
    
    // Remove tail (unless snake is growing)
    if (body_.size() > 1) {
        body_.pop_back();
    }
}

void Snake::grow() {
    // Add a new segment at the tail position
    if (!body_.empty()) {
        body_.push_back(body_.back());
    }
}

Position Snake::get_position() const {
    return head_;
}

size_t Snake::get_length() const {
    return body_.size();
}

bool Snake::check_self_collision() const {
    // Check if head collides with any body segment
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head_.x == body_[i].x && head_.y == body_[i].y) {
            return true;
        }
    }
    return false;
}