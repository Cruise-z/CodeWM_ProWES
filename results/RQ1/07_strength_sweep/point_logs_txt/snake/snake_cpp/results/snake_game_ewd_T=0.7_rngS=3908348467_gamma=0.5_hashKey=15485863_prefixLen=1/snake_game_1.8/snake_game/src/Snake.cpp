#include "Snake.h"
#include <algorithm>

Snake::Snake() : current_direction_(Direction::RIGHT) {
    // Initialize snake with a default starting position
    body_.push_back(Position(10, 10));
}

void Snake::move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Get current head position
    Position head = body_.front();
    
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
    
    // Insert new head position at the beginning
    body_.insert(body_.begin(), head);
    
    // Remove tail segment (last element)
    body_.pop_back();
}

void Snake::grow() {
    // Get current tail position
    Position tail = body_.back();
    
    // Add new segment at the tail position
    body_.push_back(tail);
}

Position Snake::getHeadPosition() const {
    return body_.front();
}

Position Snake::getTailPosition() const {
    return body_.back();
}

size_t Snake::getLength() const {
    return body_.size();
}

void Snake::setPosition(const Position& position) {
    // Clear existing body
    body_.clear();
    
    // Add new head position
    body_.push_back(position);
}

bool Snake::checkSelfCollision() const {
    // Get head position
    Position head = getHeadPosition();
    
    // Check if head collides with any body segment except the head itself
    // We skip the first element (head) since we're comparing head with body segments
    auto head_it = body_.begin();
    ++head_it; // Skip head
    
    return std::any_of(head_it, body_.end(), 
        [&head](const Position& segment) { return segment == head; });
}