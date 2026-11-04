#include "Snake.h"
#include <stdexcept>

Snake::Snake()
    : segments_{{0, 0}},
      direction_(Direction::RIGHT) {
}

void Snake::move(Direction dir) {
    // Update direction
    direction_ = dir;
    
    // Get current head position
    Position head = segments_.front();
    
    // Calculate new head position based on direction
    switch (dir) {
        case Direction::UP:
            head.y -= 1;
            break;
        case Direction::DOWN:
            head.y += 1;
            break;
        case Direction::LEFT:
            head.x -= 1;
            break;
        case Direction::RIGHT:
            head.x += 1;
            break;
    }
    
    // Insert new head position at the beginning
    segments_.insert(segments_.begin(), head);
}

void Snake::grow() {
    // Get the tail position (last segment)
    Position tail = segments_.back();
    
    // Add a new segment at the tail position
    segments_.push_back(tail);
}

Position Snake::get_position() const {
    if (segments_.empty()) {
        throw std::runtime_error("Snake has no segments");
    }
    return segments_.front();
}

uint32_t Snake::get_length() const {
    return static_cast<uint32_t>(segments_.size());
}

bool Snake::check_self_collision() const {
    if (segments_.size() < 2) {
        return false;
    }
    
    Position head = segments_.front();
    
    // Check if head collides with any body segment (excluding the head itself)
    for (size_t i = 1; i < segments_.size(); ++i) {
        if (segments_[i].x == head.x && segments_[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}