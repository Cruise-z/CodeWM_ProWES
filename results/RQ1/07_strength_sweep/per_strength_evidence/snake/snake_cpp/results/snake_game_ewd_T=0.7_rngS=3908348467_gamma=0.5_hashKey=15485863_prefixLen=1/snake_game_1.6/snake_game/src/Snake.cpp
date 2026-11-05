#include "Snake.h"
#include <stdexcept>

Snake::Snake(const Point& initial_position)
    : current_direction_(Direction::RIGHT) {
    // Initialize snake with a single segment at the initial position
    segments_.push_back(initial_position);
}

void Snake::Move(Direction direction) {
    // Store current head position
    Point head = segments_.front();
    
    // Update head position based on direction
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
    
    // Update direction
    current_direction_ = direction;
    
    // Add new head position
    segments_.insert(segments_.begin(), head);
}

void Snake::Grow() {
    // Get the position of the last segment (tail)
    Point tail = segments_.back();
    
    // Add a new segment at the tail position
    segments_.push_back(tail);
}

const Point& Snake::GetHeadPosition() const {
    // Return reference to the first segment (head)
    return segments_.front();
}

std::size_t Snake::GetLength() const {
    // Return the number of segments
    return segments_.size();
}

void Snake::SetPosition(const Point& position) {
    // Clear existing segments and set new head position
    segments_.clear();
    segments_.push_back(position);
}