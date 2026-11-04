#include "Snake.h"
#include <stdexcept>

Snake::Snake(const Point& start_position)
    : segments_{start_position},
      current_direction_(Direction::RIGHT) {
}

void Snake::move(Direction dir) {
    // Update direction
    current_direction_ = dir;
    
    // Get current head position
    Point head = segments_.front();
    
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
    
    // Remove tail (last segment) to maintain snake length
    segments_.pop_back();
}

void Snake::grow() {
    // Get current tail position
    Point tail = segments_.back();
    
    // Add new segment at the tail position
    segments_.push_back(tail);
}

Point Snake::getHeadPosition() const {
    if (segments_.empty()) {
        throw std::runtime_error("Snake has no segments");
    }
    return segments_.front();
}

std::size_t Snake::getLength() const {
    return segments_.size();
}

void Snake::setPosition(const Point& pos) {
    if (segments_.empty()) {
        segments_.push_back(pos);
    } else {
        segments_.front() = pos;
    }
}

const std::vector<Point>& Snake::getSegments() const {
    return segments_;
}