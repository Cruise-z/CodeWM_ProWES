#include "Snake.h"
#include <stdexcept>

/**
 * @brief Constructs a new Snake instance with default properties.
 * 
 * Initializes the snake with a starting position and direction.
 */
Snake::Snake() 
    : direction_(std::make_pair(1, 0))  // Start moving right
    , length_(3) {
    // Initialize snake with 3 segments in a horizontal line
    segments_.push_back(std::make_pair(5, 10));  // Head
    segments_.push_back(std::make_pair(4, 10));  // Body
    segments_.push_back(std::make_pair(3, 10));  // Tail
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
    auto new_head = std::make_pair(head.first + direction_.first, 
                                   head.second + direction_.second);
    
    // Insert new head at the beginning
    segments_.insert(segments_.begin(), new_head);
    
    // Remove the last segment (tail)
    segments_.pop_back();
}

/**
 * @brief Makes the snake grow by adding a new segment at the end.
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
    segments_.push_back(tail);
    
    // Increase length
    ++length_;
}

/**
 * @brief Sets the direction of the snake.
 * 
 * @param direction The new direction for the snake (e.g., up, down, left, right).
 */
void Snake::setDirection(const std::pair<int, int>& direction) {
    // Prevent 180-degree turns (can't reverse direction)
    if ((direction.first != 0 && direction.first == -direction_.first) ||
        (direction.second != 0 && direction.second == -direction_.second)) {
        return;
    }
    
    direction_ = direction;
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return The current direction of the snake as a pair of integers.
 */
std::pair<int, int> Snake::getDirection() const {
    return direction_;
}

/**
 * @brief Gets the position of the snake's head.
 * 
 * @return The coordinates of the snake's head as a pair of integers.
 */
std::pair<int, int> Snake::getHeadPosition() const {
    if (segments_.empty()) {
        return std::make_pair(0, 0);
    }
    return segments_.front();
}

/**
 * @brief Gets all positions of the snake's segments.
 * 
 * @return A vector containing the positions of all segments.
 */
std::vector<std::pair<int, int>> Snake::getPositions() const {
    return segments_;
}