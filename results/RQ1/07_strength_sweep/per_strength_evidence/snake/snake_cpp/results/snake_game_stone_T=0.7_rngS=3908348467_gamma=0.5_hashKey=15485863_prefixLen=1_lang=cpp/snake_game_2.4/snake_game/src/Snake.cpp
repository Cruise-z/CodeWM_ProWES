#include "Snake.h"
#include <stdexcept>

Snake::Snake(const Position& initial_position) 
    : body_{initial_position},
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
    
    // Insert new head position at the beginning
    body_.insert(body_.begin(), head);
}

void Snake::Grow() {
    // Simply add a new segment at the tail
    // The actual growth happens during the next move
    // This implementation adds a segment at the end
    if (!body_.empty()) {
        Position tail = body_.back();
        body_.push_back(tail);
    }
}

Position Snake::GetPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

std::vector<Position> Snake::GetBody() const {
    return body_;
}

bool Snake::IsCollidingWithSelf() const {
    if (body_.size() < 2) {
        return false;
    }
    
    Position head = body_.front();
    // Check if head collides with any body segment except the head itself
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    return false;
}