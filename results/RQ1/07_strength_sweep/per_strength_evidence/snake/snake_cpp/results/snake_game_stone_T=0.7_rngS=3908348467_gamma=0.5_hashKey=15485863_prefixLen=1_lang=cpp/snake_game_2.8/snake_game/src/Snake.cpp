#include "Snake.h"
#include <algorithm>

/**
 * @brief Constructs a new Snake instance with default properties.
 * 
 * Initializes the snake with a starting position and direction.
 */
Snake::Snake() : direction_({1, 0}) {
    // Initialize the snake with a single segment at the center of the map
    // Default size is 1 segment
    segments_.push_back({10, 10}); // Starting position (center of 20x20 map)
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the position of each segment of the snake based on its current direction.
 * The head moves forward while the tail follows.
 */
void Snake::move() {
    if (segments_.empty()) {
        return;
    }
    
    // Save the current head position
    auto head = segments_.front();
    
    // Calculate new head position based on direction
    head.first += direction_.first;
    head.second += direction_.second;
    
    // Insert new head at the front
    segments_.insert(segments_.begin(), head);
    
    // Remove the last segment (tail) to maintain snake length
    segments_.pop_back();
}

/**
 * @brief Increases the length of the snake by adding a new segment.
 * 
 * This method is typically called when the snake consumes food.
 */
void Snake::grow() {
    if (segments_.empty()) {
        return;
    }
    
    // Get the position of the last segment (tail)
    auto tail = segments_.back();
    
    // Add a new segment at the same position as the tail
    // This effectively increases the snake length
    segments_.push_back(tail);
}

/**
 * @brief Sets the direction of the snake's movement.
 * 
 * @param direction A pair representing the x and y components of the movement vector.
 */
void Snake::setDirection(std::pair<int, int> direction) {
    // Avoid 180-degree turns (can't reverse direction directly)
    // This prevents the snake from colliding with itself immediately
    if ((direction.first != 0 && direction.first != -direction_.first) ||
        (direction.second != 0 && direction.second != -direction_.second)) {
        direction_ = direction;
    }
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return A pair representing the x and y coordinates of the head position.
 */
std::pair<int, int> Snake::getHeadPosition() const {
    if (segments_.empty()) {
        return {0, 0};
    }
    return segments_.front();
}

/**
 * @brief Gets all positions of the snake segments.
 * 
 * @return A vector of pairs representing the positions of all segments.
 */
std::vector<std::pair<int, int>> Snake::getPositions() const {
    return segments_;
}