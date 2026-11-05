#include "Snake.h"
#include <algorithm>
#include <stdexcept>

// Static member definition for random number generator
std::mt19937 Snake::rng_;

Snake::Snake() : segments_{{5, 5}}, current_direction_(Direction::RIGHT) {
    // Initialize the random number generator with a seed
    rng_.seed(std::random_device{}());
}

Point Snake::getPosition() const {
    if (segments_.empty()) {
        throw std::runtime_error("Snake has no segments");
    }
    return segments_[0];
}

void Snake::setPosition(const Point& position) {
    if (segments_.empty()) {
        segments_.push_back(position);
    } else {
        segments_[0] = position;
    }
}

void Snake::move(Direction direction) {
    // Update the current direction
    current_direction_ = direction;
    
    // Calculate new head position based on current direction
    Point new_head = segments_[0];
    switch (direction) {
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
    
    // Insert new head position at the beginning of segments
    segments_.insert(segments_.begin(), new_head);
    
    // Remove the last segment (tail) to maintain snake length
    segments_.pop_back();
}

void Snake::grow() {
    // Get the position of the tail
    Point tail = segments_.back();
    
    // Add a new segment at the tail position
    segments_.push_back(tail);
}

size_t Snake::getLength() const {
    return segments_.size();
}

bool Snake::collidesWithSelf() const {
    if (segments_.size() < 2) {
        return false;
    }
    
    // Get the head position
    Point head = segments_[0];
    
    // Check if head collides with any body segment
    for (size_t i = 1; i < segments_.size(); ++i) {
        if (head.x == segments_[i].x && head.y == segments_[i].y) {
            return true;
        }
    }
    
    return false;
}