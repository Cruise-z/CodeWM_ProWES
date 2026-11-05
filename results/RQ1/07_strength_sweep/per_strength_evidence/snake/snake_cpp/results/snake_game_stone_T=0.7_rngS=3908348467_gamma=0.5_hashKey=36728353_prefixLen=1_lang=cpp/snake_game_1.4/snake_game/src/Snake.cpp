#include "Snake.h"
#include <algorithm>

Snake::Snake(const Map& map)
    : map_(map),
      current_direction_(Direction::RIGHT) {
    // Initialize snake with a default body (3 segments)
    body_.push_back({5, 5});
    body_.push_back({4, 5});
    body_.push_back({3, 5});
}

void Snake::move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Calculate new head position based on direction
    Position new_head = body_.front();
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
    
    // Insert new head at the beginning
    body_.insert(body_.begin(), new_head);
    
    // Remove tail (unless growing)
    body_.pop_back();
}

void Snake::grow() {
    // Grow by adding a segment at the tail
    if (!body_.empty()) {
        Position tail = body_.back();
        body_.push_back(tail);
    }
}

void Snake::setPosition(const Position& pos) {
    if (!body_.empty()) {
        body_.front() = pos;
    }
}

Position Snake::getPosition() const {
    return body_.empty() ? Position{0, 0} : body_.front();
}

std::vector<Position> Snake::getBody() const {
    return body_;
}

size_t Snake::getLength() const {
    return body_.size();
}