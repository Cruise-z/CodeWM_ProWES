#include "Snake.h"
#include <stdexcept>

Snake::Snake()
    : body_{{0, 0}},
      current_direction_(Direction::RIGHT) {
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
    
    // Remove the tail (last element) to maintain snake length
    body_.pop_back();
}

void Snake::grow() {
    // Get current tail position
    Position tail = body_.back();
    
    // Add new segment at the tail position
    body_.push_back(tail);
}

const Position& Snake::getPosition() const {
    return body_.front();
}

const std::vector<Position>& Snake::getBody() const {
    return body_;
}

void Snake::reset() {
    // Reset to initial state
    body_ = {{0, 0}};
    current_direction_ = Direction::RIGHT;
}