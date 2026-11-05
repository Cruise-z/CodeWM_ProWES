#include "Snake.h"
#include <algorithm>
#include <stdexcept>

// Direction enum definition (assuming it's defined elsewhere)
// enum class Direction : int8_t {
//     UP, DOWN, LEFT, RIGHT
// };

Snake::Snake()
    : body_({{0, 0}}),  // Initialize with one segment at origin
      current_direction_(Direction::RIGHT) {
    // Initialize snake with default length
    for (size_t i = 0; i < INITIAL_SNAKE_LENGTH - 1; ++i) {
        grow();
    }
}

void Snake::move(Direction dir) {
    // Update direction
    current_direction_ = dir;
    
    // Get current head position
    Position head = getHeadPosition();
    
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
    
    // Shift all body segments forward (remove tail, add new head)
    body_.pop_back();  // Remove tail
    body_.insert(body_.begin(), head);  // Insert new head at front
}

void Snake::grow() {
    // Get the position of the last segment (tail)
    Position tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

Position Snake::getHeadPosition() const {
    if (body_.empty()) {
        throw std::runtime_error("Snake has no body segments");
    }
    return body_.front();
}

void Snake::setPosition(const Position& pos) {
    // Clear existing body
    body_.clear();
    
    // Add initial segment at given position
    body_.push_back(pos);
}

bool Snake::collidesWithSelf() const {
    if (body_.size() < 2) {
        return false;
    }
    
    Position head = getHeadPosition();
    
    // Check if head collides with any body segment except the tail
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    
    return false;
}

size_t Snake::getLength() const {
    return body_.size();
}

void Snake::clear() {
    body_.clear();
}