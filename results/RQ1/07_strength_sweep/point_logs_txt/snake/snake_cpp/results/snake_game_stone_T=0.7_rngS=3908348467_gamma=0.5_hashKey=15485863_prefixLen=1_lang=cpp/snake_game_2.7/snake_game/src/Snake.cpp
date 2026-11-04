#include "Snake.h"
#include <stdexcept>

/**
 * @brief Constructs a new Snake instance with default properties.
 * 
 * Initializes the snake with a starting position and direction.
 */
Snake::Snake() 
    : direction_(std::make_pair(1, 0)) {  // Start moving right
    // Initialize with a simple body consisting of 3 segments
    segments_.push_back(std::make_pair(10, 10));  // Head
    segments_.push_back(std::make_pair(9, 10));   // Body segment
    segments_.push_back(std::make_pair(8, 10));   // Body segment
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
    auto head_pos = segments_.front();
    
    // Calculate new head position based on direction
    auto new_head = std::make_pair(
        head_pos.first + direction_.first,
        head_pos.second + direction_.second
    );
    
    // Insert new head position at the beginning
    segments_.insert(segments_.begin(), new_head);
    
    // Remove the last segment (tail)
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
    auto tail_pos = segments_.back();
    
    // Add a new segment at the same position as the tail
    segments_.push_back(tail_pos);
}

/**
 * @brief Sets the direction of the snake's movement.
 * 
 * @param direction A pair representing the x and y components of the movement vector.
 */
void Snake::setDirection(std::pair<int, int> direction) {
    // Avoid 180-degree turns (can't reverse direction)
    if ((direction.first != 0 && direction.first == -direction_.first) ||
        (direction.second != 0 && direction.second == -direction_.second)) {
        return;
    }
    
    direction_ = direction;
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return A pair representing the x and y coordinates of the head position.
 */
std::pair<int, int> Snake::getHeadPosition() const {
    if (segments_.empty()) {
        return std::make_pair(0, 0);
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