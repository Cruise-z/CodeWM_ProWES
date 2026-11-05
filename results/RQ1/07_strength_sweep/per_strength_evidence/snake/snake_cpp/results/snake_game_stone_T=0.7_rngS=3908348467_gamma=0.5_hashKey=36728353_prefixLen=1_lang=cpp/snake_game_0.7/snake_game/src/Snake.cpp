#include "Snake.h"
#include <algorithm>

Snake::Snake(const Map& map) 
    : current_direction_(Direction::RIGHT) {
    // Initialize snake with initial length and position
    for (int i = 0; i < kInitialLength; ++i) {
        body_.push_back({kInitialX - i, kInitialY});
    }
}

void Snake::Move(Direction direction) {
    // Prevent 180-degree turns
    if ((direction == Direction::UP && current_direction_ != Direction::DOWN) ||
        (direction == Direction::DOWN && current_direction_ != Direction::UP) ||
        (direction == Direction::LEFT && current_direction_ != Direction::RIGHT) ||
        (direction == Direction::RIGHT && current_direction_ != Direction::LEFT)) {
        current_direction_ = direction;
    }

    // Calculate new head position based on current direction
    Position new_head = body_.front();
    switch (current_direction_) {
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
    
    // Remove tail (unless growing)
    body_.pop_back();
}

void Snake::Grow() {
    // Add a new segment at the tail position
    if (!body_.empty()) {
        body_.push_back(body_.back());
    }
}

Position Snake::GetHeadPosition() const {
    return body_.empty() ? Position{0, 0} : body_.front();
}

std::vector<Position> Snake::GetBody() const {
    return body_;
}

bool Snake::IsCollidingWithSelf() const {
    if (body_.size() < 2) {
        return false;
    }
    
    Position head = body_.front();
    // Check if head collides with any body segment except the tail
    for (size_t i = 1; i < body_.size() - 1; ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    
    return false;
}

bool Snake::IsOutOfBounds(const Map& map) const {
    if (body_.empty()) {
        return false;
    }
    
    Position head = body_.front();
    return !map.IsWithinBounds(head.x, head.y);
}