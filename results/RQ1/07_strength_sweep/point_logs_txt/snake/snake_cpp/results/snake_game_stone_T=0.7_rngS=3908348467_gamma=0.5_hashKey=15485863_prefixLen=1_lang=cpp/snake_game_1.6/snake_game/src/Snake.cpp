#include "Snake.h"
#include <stdexcept>

Snake::Snake(const Position& initial_position) 
    : body_{initial_position}, 
      current_direction_(Direction::RIGHT) {}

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
}

void Snake::Grow() {
    // Simply add a new segment at the tail (no change in tail position)
    // This will cause the snake to grow by one segment
    if (!body_.empty()) {
        body_.push_back(body_.back());
    }
}

Position Snake::GetPosition() const {
    if (body_.empty()) {
        return {0, 0}; // Default position if snake has no body
    }
    return body_.front(); // Return head position
}

void Snake::SetPosition(const Position& position) {
    if (!body_.empty()) {
        body_.front() = position;
    } else {
        body_.push_back(position);
    }
}

std::vector<Position> Snake::GetBody() const {
    return body_;
}