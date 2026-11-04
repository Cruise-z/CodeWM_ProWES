#include "Snake.h"
#include <algorithm>
#include <stdexcept>

Snake::Snake() : segments_{{0, 0}}, current_direction_(Direction::RIGHT) {
    // Initialize snake with one segment at the center of the map
    // Default position is (0, 0) as per design
}

void Snake::move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Get current head position
    Position head = segments_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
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
    
    // Insert new head position at the beginning of segments
    segments_.insert(segments_.begin(), head);
    
    // Remove tail segment (unless growing)
    segments_.pop_back();
}

void Snake::grow() {
    // Get current tail position
    Position tail = segments_.back();
    
    // Add new segment at the tail position
    segments_.push_back(tail);
}

Position Snake::get_position() const {
    if (segments_.empty()) {
        throw std::runtime_error("Snake has no segments");
    }
    return segments_.front();
}

size_t Snake::get_length() const {
    return segments_.size();
}

bool Snake::has_collided_with_self() const {
    if (segments_.size() < 2) {
        return false;
    }
    
    // Get head position
    Position head = segments_.front();
    
    // Check if head collides with any other segment
    for (size_t i = 1; i < segments_.size(); ++i) {
        if (segments_[i].x == head.x && segments_[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}