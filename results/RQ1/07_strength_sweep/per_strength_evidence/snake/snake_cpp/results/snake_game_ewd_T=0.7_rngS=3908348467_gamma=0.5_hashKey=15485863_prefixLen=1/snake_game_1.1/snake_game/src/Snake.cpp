#include "Snake.h"
#include <algorithm>

Snake::Snake(const Position& initial_position) 
    : body_{initial_position}, 
      current_direction_(Direction::RIGHT) {}

void Snake::Move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Calculate new head position based on current direction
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
    
    // Insert new head at the beginning of the body
    body_.insert(body_.begin(), new_head);
}

void Snake::Grow() {
    // Add a new segment at the tail (last element)
    if (!body_.empty()) {
        body_.push_back(body_.back());
    }
}

Position Snake::GetHead() const {
    return body_.empty() ? Position{0, 0} : body_.front();
}

std::vector<Position> Snake::GetBody() const {
    return body_;
}

bool Snake::IsSelfColliding() const {
    if (body_.size() < 2) {
        return false;
    }
    
    const Position& head = body_.front();
    // Check if head collides with any body segment
    return std::any_of(body_.begin() + 1, body_.end(),
                       [&head](const Position& segment) {
                           return segment.x == head.x && segment.y == head.y;
                       });
}