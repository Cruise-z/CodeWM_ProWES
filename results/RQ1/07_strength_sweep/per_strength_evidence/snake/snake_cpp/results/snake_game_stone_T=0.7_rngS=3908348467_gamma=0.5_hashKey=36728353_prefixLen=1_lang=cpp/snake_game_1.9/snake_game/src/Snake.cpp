#include "Snake.h"
#include <stdexcept>

Snake::Snake()
    : body_{{5, 5}},  // Initialize snake at center position (5,5)
      direction_(Direction::RIGHT) {
}

void Snake::move(Direction direction) {
    // Update direction
    direction_ = direction;
    
    // Get current head position
    Point head = body_.front();
    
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
    
    // Insert new head position at beginning of body
    body_.insert(body_.begin(), head);
    
    // Remove tail segment (unless snake grows)
    body_.pop_back();
}

void Snake::grow() {
    // Get current tail position
    Point tail = body_.back();
    
    // Add new segment at tail position
    body_.push_back(tail);
}

Point Snake::getPosition() const {
    if (body_.empty()) {
        throw std::runtime_error("Snake body is empty");
    }
    return body_.front();
}

void Snake::setPosition(const Point& position) {
    if (body_.empty()) {
        body_.push_back(position);
    } else {
        body_.front() = position;
    }
}

size_t Snake::getLength() const {
    return body_.size();
}