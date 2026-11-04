#include "Food.h"
#include <random>

/**
 * @brief Construct a new Food object
 * 
 * Initializes the food at a default position.
 */
Food::Food() : position_{0, 0}, consumed_(true) {
    // Food is initially consumed to force generation on first use
}

/**
 * @brief Generate new food at a random position
 * 
 * Places the food at a random valid position on the game map,
 * ensuring it doesn't overlap with the snake's current position.
 * 
 * @param snake The current snake object to avoid overlapping with
 * @param map_width Width of the game map
 * @param map_height Height of the game map
 */
void Food::generate(const Snake& snake, std::int32_t map_width, std::int32_t map_height) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<std::int32_t> x_dist(0, map_width - 1);
    std::uniform_int_distribution<std::int32_t> y_dist(0, map_height - 1);
    
    // Get snake positions to avoid overlapping
    const auto& snake_positions = snake.getPositions();
    
    bool valid_position = false;
    std::int32_t new_x, new_y;
    
    // Keep generating positions until we find one that doesn't overlap with snake
    while (!valid_position) {
        new_x = x_dist(gen);
        new_y = y_dist(gen);
        
        valid_position = true;
        
        // Check if the new position overlaps with any snake segment
        for (const auto& segment : snake_positions) {
            if (segment.x == new_x && segment.y == new_y) {
                valid_position = false;
                break;
            }
        }
    }
    
    // Set the food position
    position_ = {new_x, new_y};
    consumed_ = false;
}

/**
 * @brief Consume the food
 * 
 * Marks the food as consumed and prepares it for regeneration.
 * This method is typically called when the snake eats the food.
 */
void Food::consume() {
    consumed_ = true;
}

/**
 * @brief Get the current position of the food
 * 
 * @return Position of the food
 */
const Position& Food::getPosition() const {
    return position_;
}

/**
 * @brief Check if food is currently consumed
 * 
 * @return true if food is consumed, false otherwise
 */
bool Food::isConsumed() const {
    return consumed_;
}

/**
 * @brief Set the position of the food
 * 
 * @param position New food position
 */
void Food::setPosition(const Position& position) {
    position_ = position;
}