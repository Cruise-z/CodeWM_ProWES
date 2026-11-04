#include "Snake.h"
#include <stdexcept>

Snake::Snake(const Position& initial_position) 
    : body_{initial_position}, 
      current_direction_(Direction::RIGHT) {}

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
    
    // Insert new head position at front
    body_.insert(body_.begin(), head);
}

void Snake::grow() {
    // Grow by keeping the tail position
    // This means we don't remove the last element, effectively increasing the size
    // The actual implementation depends on how you want to handle the tail
    // For simplicity, we'll just keep the current body size
    // In a more complex implementation, you might want to track the tail separately
}

Position Snake::get_position() const {
    if (body_.empty()) {
        throw std::runtime_error("Snake body is empty");
    }
    return body_.front();
}

std::vector<Position> Snake::get_body() const {
    return body_;
}

void Snake::reset(const Position& initial_position) {
    body_.clear();
    body_.push_back(initial_position);
    current_direction_ = Direction::RIGHT;
}