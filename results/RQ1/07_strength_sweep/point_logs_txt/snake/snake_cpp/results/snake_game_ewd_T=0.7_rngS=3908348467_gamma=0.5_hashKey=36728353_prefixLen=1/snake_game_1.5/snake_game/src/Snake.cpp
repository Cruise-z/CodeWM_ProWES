#include "Snake.h"
#include <algorithm>

// Static member initialization
const std::pair<int, int> Snake::INITIAL_DIRECTION = {1, 0};

// Constructor implementation
Snake::Snake() 
    : body_(INITIAL_LENGTH)
    , direction_(INITIAL_DIRECTION) {
    // Initialize snake body segments at default starting position
    for (int i = 0; i < INITIAL_LENGTH; ++i) {
        body_[i] = {INITIAL_LENGTH - 1 - i, 0};  // Place snake horizontally at top-left
    }
}

// Move the snake one step in the current direction
void Snake::move() {
    if (body_.empty()) return;
    
    // Save the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    head.first += direction_.first;
    head.second += direction_.second;
    
    // Shift all body segments forward
    for (size_t i = body_.size() - 1; i > 0; --i) {
        body_[i] = body_[i - 1];
    }
    
    // Set new head position
    body_[0] = head;
}

// Grow the snake by one unit
void Snake::grow() {
    if (body_.empty()) return;
    
    // Add new segment at the tail position
    body_.push_back(body_.back());
}

// Get the current position of the snake's head
std::pair<int, int> Snake::getPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

// Set the snake's head position
void Snake::setPosition(const std::pair<int, int>& position) {
    if (!body_.empty()) {
        body_[0] = position;
    }
}

// Get the current length of the snake
int Snake::getLength() const {
    return static_cast<int>(body_.size());
}

// Get the snake's body segments
std::vector<std::pair<int, int>> Snake::getBody() const {
    return body_;
}

// Set the direction the snake should move next
void Snake::setDirection(const std::pair<int, int>& direction) {
    // Prevent 180-degree turns (can't reverse direction directly)
    if ((direction.first != -direction_.first) || (direction.second != -direction_.second)) {
        direction_ = direction;
    }
}

// Get the current movement direction of the snake
std::pair<int, int> Snake::getDirection() const {
    return direction_;
}