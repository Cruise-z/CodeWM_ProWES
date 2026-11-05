#include "Snake.h"
#include <stdexcept>

const int Snake::UP = 0;
const int Snake::DOWN = 1;
const int Snake::LEFT = 2;
const int Snake::RIGHT = 3;

Snake::Snake() 
    : body_({{10, 10}}),  // Start with one segment at center
      direction_(RIGHT) {   // Start moving right
}

void Snake::Move() {
    if (body_.empty()) {
        return;
    }
    
    // Get current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case UP:
            head.second -= 1;
            break;
        case DOWN:
            head.second += 1;
            break;
        case LEFT:
            head.first -= 1;
            break;
        case RIGHT:
            head.first += 1;
            break;
        default:
            throw std::invalid_argument("Invalid snake direction");
    }
    
    // Insert new head at front
    body_.insert(body_.begin(), head);
    
    // Remove tail (unless growing)
    body_.pop_back();
}

void Snake::Grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get current tail position
    auto tail = body_.back();
    
    // Add new segment at tail position
    body_.push_back(tail);
}

int Snake::GetLength() const {
    return static_cast<int>(body_.size());
}

std::pair<int, int> Snake::GetHeadPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

const std::vector<std::pair<int, int>>& Snake::GetBody() const {
    return body_;
}

void Snake::SetDirection(int direction) {
    // Validate direction
    if (direction < UP || direction > RIGHT) {
        throw std::invalid_argument("Invalid direction value");
    }
    
    // Prevent 180-degree turns
    if ((direction == UP && direction_ == DOWN) ||
        (direction == DOWN && direction_ == UP) ||
        (direction == LEFT && direction_ == RIGHT) ||
        (direction == RIGHT && direction_ == LEFT)) {
        return; // Don't allow reverse direction
    }
    
    direction_ = direction;
}

int Snake::GetDirection() const {
    return direction_;
}