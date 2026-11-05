#include "Snake.h"
#include <stdexcept>

Snake::Snake() : current_direction_(Direction::RIGHT) {
    // Initialize snake with a single segment at the center of the map
    body_.push_back({10, 10});
}

Snake::~Snake() = default;

void Snake::move(Direction direction) {
    // Update the current direction
    current_direction_ = direction;
    
    // Get the current head position
    Position head = body_[0];
    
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
    
    // Insert new head at the beginning of the body
    body_.insert(body_.begin(), head);
    
    // Remove the tail (last segment) to maintain snake length
    body_.pop_back();
}

void Snake::grow() {
    // Get the current tail position
    Position tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

void Snake::setPosition(const Position& pos) {
    if (!body_.empty()) {
        body_[0] = pos;
    }
}

Position Snake::getPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_[0];
}

std::vector<Position> Snake::getBody() const {
    return body_;
}

int Snake::getLength() const {
    return static_cast<int>(body_.size());
}