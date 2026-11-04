#include "Snake.h"
#include <algorithm>

Snake::Snake()
    : body_{{0, 0}},
      current_direction_(Direction::RIGHT) {
    // Initialize the snake with a single segment at position (0, 0)
    // and set the initial direction to RIGHT
}

void Snake::move(Direction direction) {
    // Update the direction
    current_direction_ = direction;
    
    // Get the current head position
    Point head = body_.front();
    
    // Calculate the new head position based on direction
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
    
    // Insert the new head position at the beginning of the body
    body_.insert(body_.begin(), head);
    
    // Remove the last segment (tail) to maintain the snake's length
    // unless the snake is growing, which is handled by the grow() method
    if (!body_.empty()) {
        body_.pop_back();
    }
}

void Snake::grow() {
    // Get the position of the last segment (tail)
    Point tail = body_.back();
    
    // Add a new segment at the tail position
    // This effectively increases the snake's length by one
    body_.push_back(tail);
}

Point Snake::getPosition() const {
    // Return the position of the snake's head (first element)
    return body_.front();
}

void Snake::setPosition(const Point& position) {
    // Set the position of the snake's head
    if (!body_.empty()) {
        body_.front() = position;
    }
}

std::vector<Point> Snake::getBody() const {
    // Return the complete body of the snake
    return body_;
}