#include "Snake.h"
#include <algorithm>

Snake::Snake(int initial_length)
    : initial_length_(initial_length) {
    // Initialize snake body with default position (0,0) and given length
    body_.clear();
    for (int i = 0; i < initial_length_; ++i) {
        body_.push_back({0, i});
    }
    direction_ = Direction::UP;
}

void Snake::move(Direction dir) {
    // Update direction
    setDirection(dir);
    
    // Calculate new head position based on current direction
    Position new_head = body_.front();
    switch (direction_) {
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
    
    // Insert new head at beginning of body
    body_.insert(body_.begin(), new_head);
    
    // Remove tail (last element) to simulate movement
    body_.pop_back();
}

void Snake::grow() {
    // Add a new segment at the end of the snake body
    if (!body_.empty()) {
        Position tail = body_.back();
        body_.push_back(tail);
    }
}

void Snake::setDirection(Direction dir) {
    direction_ = dir;
}

Direction Snake::getDirection() const {
    return direction_;
}

Position Snake::getPosition() const {
    return body_.front();
}

std::vector<Position> Snake::getBody() const {
    return body_;
}

void Snake::setPosition(const Position& pos) {
    if (!body_.empty()) {
        // Replace the head position
        body_.front() = pos;
    }
}

bool Snake::checkCollision(const Map& map) const {
    // Check if head is outside the map boundaries
    Position head = body_.front();
    return !map.isInside(head);
}

bool Snake::checkSelfCollision() const {
    // Check if head collides with any part of the body
    Position head = body_.front();
    // Start from index 1 to avoid comparing head with itself
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    return false;
}