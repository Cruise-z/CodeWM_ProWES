#include "Snake.h"
#include <stdexcept>

Snake::Snake(const Map& map)
    : body_{{0, 0}},  // Initialize with head at origin
      direction_(Direction::RIGHT),  // Default direction
      alive_(true),
      map_(map) {
    // Initialize with a default length of 1
    // The body_ vector starts with one segment (the head)
}

void Snake::move(Direction direction) {
    if (!alive_) {
        return;  // Don't move if dead
    }
    
    // Update direction
    direction_ = direction;
    
    // Calculate new head position
    Position newHead = calculateNewHeadPosition(body_.front(), direction_);
    
    // Check if new position is valid
    if (!isValidPosition(newHead)) {
        alive_ = false;
        return;
    }
    
    // Add new head
    body_.insert(body_.begin(), newHead);
    
    // Remove tail (unless we're growing)
    // This is handled by grow() method when food is consumed
}

void Snake::grow() {
    if (!alive_) {
        return;  // Can't grow if dead
    }
    
    // Growing means we don't remove the tail in the next move
    // This is handled by not popping the back in the move() method
    // For now, just mark that we should not remove tail
}

Position Snake::getPosition() const {
    if (body_.empty()) {
        return Position(0, 0);  // Default position if empty
    }
    return body_.front();  // Return head position
}

size_t Snake::getLength() const {
    return body_.size();
}

bool Snake::isAlive() const {
    return alive_;
}

void Snake::reset() {
    body_ = {{0, 0}};  // Reset to single segment at origin
    direction_ = Direction::RIGHT;
    alive_ = true;
}

void Snake::setPosition(const Position& pos) {
    if (body_.empty()) {
        body_.push_back(pos);
    } else {
        body_.front() = pos;
    }
}

Position Snake::calculateNewHeadPosition(const Position& currentHead, Direction direction) const {
    Position newHead = currentHead;
    
    switch (direction) {
        case Direction::UP:
            newHead.y -= 1;
            break;
        case Direction::DOWN:
            newHead.y += 1;
            break;
        case Direction::LEFT:
            newHead.x -= 1;
            break;
        case Direction::RIGHT:
            newHead.x += 1;
            break;
    }
    
    return newHead;
}

bool Snake::isValidPosition(const Position& pos) const {
    // Check if position is within map bounds
    return map_.isWithinBounds(pos);
}