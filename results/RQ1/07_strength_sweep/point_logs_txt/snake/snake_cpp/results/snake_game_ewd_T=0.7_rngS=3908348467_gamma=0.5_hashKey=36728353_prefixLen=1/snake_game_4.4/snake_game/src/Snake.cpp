#include "Snake.h"
#include "Map.h"
#include <stdexcept>

Snake::Snake(const Map& map) 
    : map_(map),
      current_direction_(Direction::RIGHT) {
    // Initialize snake with a single segment at the center of the map
    // For simplicity, we'll place it at position (0, 0) assuming it's valid
    segments_.push_back({0, 0});
}

void Snake::move(Direction direction) {
    if (segments_.empty()) {
        return;
    }

    // Update current direction
    current_direction_ = direction;

    // Calculate new head position
    Position new_head = calculateNextHeadPosition(segments_[0], direction);

    // Insert new head at the beginning
    segments_.insert(segments_.begin(), new_head);
}

void Snake::grow() {
    if (segments_.empty()) {
        return;
    }

    // Add a new segment at the tail (last position)
    Position tail = segments_.back();
    segments_.push_back(tail);
}

const std::vector<Position>& Snake::getSegments() const {
    return segments_;
}

void Snake::setPosition(const Position& pos) {
    if (!segments_.empty()) {
        segments_[0] = pos;
    }
}

bool Snake::checkSelfCollision() const {
    if (segments_.size() < 2) {
        return false;
    }

    Position head = segments_[0];
    for (size_t i = 1; i < segments_.size(); ++i) {
        if (head == segments_[i]) {
            return true;
        }
    }
    return false;
}

Position Snake::calculateNextHeadPosition(const Position& head, Direction direction) const {
    Position next_head = head;
    
    switch (direction) {
        case Direction::UP:
            next_head.y -= 1;
            break;
        case Direction::DOWN:
            next_head.y += 1;
            break;
        case Direction::LEFT:
            next_head.x -= 1;
            break;
        case Direction::RIGHT:
            next_head.x += 1;
            break;
    }
    
    return next_head;
}