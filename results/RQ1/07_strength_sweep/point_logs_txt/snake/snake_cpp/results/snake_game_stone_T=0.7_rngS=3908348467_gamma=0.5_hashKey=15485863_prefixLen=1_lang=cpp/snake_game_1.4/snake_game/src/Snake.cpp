#include "Snake.h"
#include <stdexcept>

Snake::Snake()
    : body_{{0, 0}},  // Initialize snake with one segment at origin
      current_direction_(Direction::RIGHT) {
}

void Snake::Move(Direction direction) {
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
    
    // Insert new head position at front
    body_.insert(body_.begin(), head);
    
    // Remove tail (unless growing)
    body_.pop_back();
}

void Snake::Grow() {
    // Get current tail position
    Position tail = body_.back();
    
    // Add new segment at tail position
    body_.push_back(tail);
}

Position Snake::GetPosition() const {
    if (body_.empty()) {
        throw std::runtime_error("Snake has no body segments");
    }
    return body_.front();  // Head position
}

void Snake::SetPosition(Position pos) {
    if (body_.empty()) {
        body_.push_back(pos);
    } else {
        body_.front() = pos;
    }
}

std::vector<Position> Snake::GetBody() const {
    return body_;
}