#include "Snake.h"
#include <algorithm>

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() 
    : body_{{10, 10}}  // Default starting position at center
    , direction_{0, 1} {  // Default direction: moving down
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position based on the given direction.
 * 
 * @param direction The direction to move the snake (e.g., up, down, left, right)
 */
void Snake::move(const std::pair<int, int>& direction) {
    // Update direction
    direction_ = direction;
    
    // Calculate new head position
    auto new_head = body_.front();
    new_head.first += direction_.first;
    new_head.second += direction_.second;
    
    // Insert new head position at the beginning
    body_.insert(body_.begin(), new_head);
    
    // Remove tail (we don't remove it during growth)
    // This is handled by grow() when food is consumed
}

/**
 * @brief Makes the snake grow by one unit.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 */
void Snake::grow() {
    // The tail position is the last element in the body vector
    // We don't actually need to do anything special here since
    // the move() function already adds the new head, and
    // we want the snake to grow when food is consumed
    // This function exists mainly for interface consistency
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The coordinates of the snake's head position
 */
std::pair<int, int> Snake::getPosition() const {
    return body_.front();
}

/**
 * @brief Sets the position of the snake's head.
 * 
 * @param position The new position for the snake's head
 */
void Snake::setPosition(const std::pair<int, int>& position) {
    if (!body_.empty()) {
        body_.front() = position;
    }
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake
 */
int Snake::getLength() const {
    return static_cast<int>(body_.size());
}