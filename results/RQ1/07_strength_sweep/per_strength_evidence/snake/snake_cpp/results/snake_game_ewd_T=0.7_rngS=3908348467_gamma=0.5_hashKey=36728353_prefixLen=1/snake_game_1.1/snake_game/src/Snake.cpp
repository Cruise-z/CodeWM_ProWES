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
    
    // Insert new head at the beginning of the body
    body_.insert(body_.begin(), new_head);
}

void Snake::grow() {
    // Simply add a new segment at the tail (last element)
    // The actual growth happens naturally during movement
    // We just need to make sure the tail doesn't get removed
    // In this implementation, the tail removal is handled in the Game loop
    // So we just need to ensure the body size increases
    // The actual segment addition is handled by the move() method
    // For now, we don't do anything special here since move() already handles it
}

Point Snake::getHeadPosition() const {
    if (body_.empty()) {
        throw std::runtime_error("Snake has no body segments");
    }
    return body_.front();
}

const std::vector<Point>& Snake::getBody() const {
    return body_;
}

void Snake::setPosition(const Point& position) {
    if (body_.empty()) {
        body_.push_back(position);
    } else {
        body_.front() = position;
    }
}