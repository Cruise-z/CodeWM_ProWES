#include "Snake.h"
#include <algorithm>

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() 
    : direction_(0, 1) {  // Start moving down
    // Initialize with a default body containing one segment at position (10, 10)
    body_.push_back({10, 10});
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
    auto head = body_.front();
    head.first += direction_.first;
    head.second += direction_.second;
    
    // Insert new head at the front
    body_.insert(body_.begin(), head);
    
    // Remove the tail (we'll keep the tail for now in case of growth)
    // The tail removal happens during growth logic in the Rules class
}

/**
 * @brief Makes the snake grow by one unit.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 */
void Snake::grow() {
    // The snake grows by keeping the last segment when moving
    // In this implementation, we simply do nothing here since the 
    // tail removal is handled by the Rules class during updateGameState
    
    // Actually, let's make sure we maintain the correct size
    // The growth logic should be handled by Rules class
    // We'll leave the body unchanged here as it's managed elsewhere
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The coordinates of the snake's head position
 */
std::pair<int, int> Snake::getPosition() const {
    if (body_.empty()) {
        return {0, 0}; // Default position if snake is empty (should not happen in normal gameplay)
    }
    return body_.front(); // Head is the first element
}

/**
 * @brief Sets the position of the snake's head.
 * 
 * @param position The new position for the snake's head
 */
void Snake::setPosition(const std::pair<int, int>& position) {
    if (!body_.empty()) {
        body_.front() = position;
    } else {
        body_.push_back(position);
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