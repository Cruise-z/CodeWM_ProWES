#include "Snake.h"
#include <stdexcept>

Snake::Snake(const Point& start_position)
    : body_{start_position},
      current_direction_(Direction::RIGHT) {}

void Snake::move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Calculate new head position based on current direction
    Point new_head = body_.front();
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
    
    // Add new head position to body
    body_.insert(body_.begin(), new_head);
}

void Snake::grow() {
    // Simply add a new segment at the tail (last position)
    // This effectively increases the snake length by one
    if (!body_.empty()) {
        body_.push_back(body_.back());
    }
}

Point Snake::getHeadPosition() const {
    if (body_.empty()) {
        return Point(0, 0);
    }
    return body_.front();
}

const std::vector<Point>& Snake::getBody() const {
    return body_;
}

void Snake::setPosition(const Point& position) {
    if (!body_.empty()) {
        body_.front() = position;
    } else {
        body_.push_back(position);
    }
}