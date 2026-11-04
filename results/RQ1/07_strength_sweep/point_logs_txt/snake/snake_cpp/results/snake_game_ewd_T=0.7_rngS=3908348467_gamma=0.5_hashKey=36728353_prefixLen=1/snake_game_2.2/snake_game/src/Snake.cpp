#include "Snake.h"
#include <algorithm>
#include <stdexcept>

/**
 * @brief Constructs a new Snake object with default size and position.
 */
Snake::Snake() 
    : body_(initial_length_)
    , current_direction_(Direction::RIGHT) {
    // Initialize snake body at center of the map
    // For simplicity, we'll place it at positions (10,10) to (12,10) for a length of 3
    for (uint16_t i = 0; i < initial_length_; ++i) {
        body_[i] = Point(10 - i, 10);
    }
}

/**
 * @brief Moves the snake in the specified direction.
 * @param direction The direction to move the snake.
 */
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
    
    // Insert new head at front
    body_.insert(body_.begin(), head);
    
    // Remove tail (last element)
    body_.pop_back();
}

/**
 * @brief Makes the snake grow by one segment.
 */
void Snake::grow() {
    // Grow by adding a new segment at the tail
    if (!body_.empty()) {
        Point tail = body_.back();
        body_.push_back(tail);
    }
}

/**
 * @brief Sets the position of the snake's head.
 * @param position The new position for the snake's head.
 */
void Snake::setPosition(const Point& position) {
    if (!body_.empty()) {
        body_.front() = position;
    }
}

/**
 * @brief Gets the current position of the snake's head.
 * @return The position of the snake's head.
 */
Point Snake::getPosition() const {
    if (body_.empty()) {
        return Point(0, 0);
    }
    return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * @return The length of the snake.
 */
uint16_t Snake::getLength() const {
    return static_cast<uint16_t>(body_.size());
}

/**
 * @brief Gets the body segments of the snake.
 * @return Vector containing all body segments.
 */
const std::vector<Point>& Snake::getBody() const {
    return body_;
}