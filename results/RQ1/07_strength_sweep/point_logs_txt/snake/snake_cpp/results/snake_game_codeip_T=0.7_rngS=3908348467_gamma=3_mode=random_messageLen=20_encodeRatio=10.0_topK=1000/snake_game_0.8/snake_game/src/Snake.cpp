#include "Snake.h"
#include "Map.h"
#include <algorithm>
#include <iostream>

Snake::Snake()
    : segments_{{5, 5}},  // Initialize with one segment at center
      direction_(Direction::RIGHT) {
}

Position Snake::getHeadPosition() const {
    return segments_.front();
}

Direction Snake::getDirection() const {
    return direction_;
}

void Snake::setDirection(Direction direction) {
    // Prevent 180-degree turns
    if ((direction == Direction::UP && direction_ != Direction::DOWN) ||
        (direction == Direction::DOWN && direction_ != Direction::UP) ||
        (direction == Direction::LEFT && direction_ != Direction::RIGHT) ||
        (direction == Direction::RIGHT && direction_ != Direction::LEFT)) {
        direction_ = direction;
    }
}

std::size_t Snake::getLength() const {
    return segments_.size();
}

void Snake::setPosition(const Position& position) {
    segments_.clear();
    segments_.push_back(position);
}

bool Snake::checkSelfCollision(const Map& map) const {
    Position head = segments_.front();
    
    // Check if head collides with any body segment
    for (std::size_t i = 1; i < segments_.size(); ++i) {
        if (head == segments_[i]) {
            return true;
        }
    }
    
    return false;
}

void Snake::move() {
    if (segments_.empty()) {
        return;
    }
    
    Position head = segments_.front();
    Position newHead;
    
    switch (direction_) {
        case Direction::UP:
            newHead = {head.x, head.y - 1};
            break;
        case Direction::DOWN:
            newHead = {head.x, head.y + 1};
            break;
        case Direction::LEFT:
            newHead = {head.x - 1, head.y};
            break;
        case Direction::RIGHT:
            newHead = {head.x + 1, head.y};
            break;
    }
    
    // Insert new head position
    segments_.insert(segments_.begin(), newHead);
    
    // Remove tail (unless we're growing)
    // This will be handled by the caller after checking for food consumption
}

void Snake::grow() {
    // Grow means we don't remove the tail in the next move
    // The tail removal happens in the move() function
    // So we just need to ensure that we don't remove the tail
    // This is handled by not calling removeTail() after a grow operation
    // The actual growth is implemented in move() which adds a new head
    // We don't need to do anything special here
}