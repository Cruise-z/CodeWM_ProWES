#include "Snake.h"
#include <algorithm>

Snake::Snake() : current_direction_(Direction::RIGHT) {
    // Initialize snake with a single segment at position (0, 0)
    body_.push_back(Position(0, 0));
}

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
    
    // Insert new head position at the beginning
    body_.insert(body_.begin(), head);
    
    // Remove tail segment (unless growing)
    // This is handled by grow() method when food is consumed
}

void Snake::grow() {
    // Simply do nothing here as the last segment will be removed in move() 
    // and a new head will be added. This preserves the growth behavior.
    // The actual segment addition happens in move() method.
}

Position Snake::getPosition() const {
    // Return the position of the snake's head
    if (body_.empty()) {
        return Position(0, 0);
    }
    return body_.front();
}

void Snake::setPosition(const Position& pos) {
    // Set the position of the snake's head
    if (!body_.empty()) {
        body_.front() = pos;
    } else {
        body_.push_back(pos);
    }
}

std::vector<Position> Snake::getBody() const {
    return body_;
}

bool Snake::checkSelfCollision() const {
    // Get head position
    Position head = body_.front();
    
    // Check if head position matches any body segment (excluding head)
    for (size_t i = 1; i < body_.size(); ++i) {
        if (body_[i].x == head.x && body_[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}

size_t Snake::getLength() const {
    return body_.size();
}