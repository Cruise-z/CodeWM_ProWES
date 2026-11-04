#include "Snake.h"
#include <stdexcept>

Snake::Snake(const Point& initial_position)
    : current_direction_(Direction::RIGHT) {
    // Initialize snake body with one segment at the initial position
    body_.push_back(initial_position);
}

void Snake::move(Direction direction) {
    // Update current direction
    current_direction_ = direction;
    
    // Get current head position
    Point head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head.y--;
            break;
        case Direction::DOWN:
            head.y++;
            break;
        case Direction::LEFT:
            head.x--;
            break;
        case Direction::RIGHT:
            head.x++;
            break;
    }
    
    // Insert new head position at the beginning of the body vector
    body_.insert(body_.begin(), head);
    
    // Remove the last segment (tail) to simulate movement
    body_.pop_back();
}

void Snake::grow() {
    // Get the current tail position
    Point tail = body_.back();
    
    // Add a new segment at the tail position to make the snake longer
    body_.push_back(tail);
}

Point Snake::getHeadPosition() const {
    // Return the position of the snake's head (first element in body_)
    return body_.front();
}

const std::vector<Point>& Snake::getBody() const {
    // Return the entire body of the snake
    return body_;
}

bool Snake::checkSelfCollision() const {
    // Get the head position
    Point head = getHeadPosition();
    
    // Iterate through the body segments (excluding the head)
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head == body_[i]) {
            return true; // Collision detected
        }
    }
    
    return false; // No collision
}