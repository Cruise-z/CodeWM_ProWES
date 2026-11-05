#include "Food.h"
#include <random>

/**
 * @brief Construct a new Food object
 * 
 * Initializes the food at a default position.
 */
Food::Food() 
    : position_{0, 0}
    , consumed_(true) {  // Food is initially consumed until generated
}

/**
 * @brief Generate new food at a random position
 * 
 * Places the food at a random valid position on the game map,
 * ensuring it doesn't overlap with the snake's current position.
 * 
 * @param snake The snake object to avoid overlapping with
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
    Position new_position;
    
    // Keep generating positions until we find one that doesn't overlap with snake
    while (!valid_position) {
        new_position.x = x_dist(gen);
        new_position.y = y_dist(gen);
        
        // Check if this position overlaps with any snake segment
        valid_position = true;
        for (const auto& segment : snake_positions) {
            if (segment.x == new_position.x && segment.y == new_position.y) {
                valid_position = false;
                break;
            }
        }
    }
    
    // Set the new position and mark as not consumed
    position_ = new_position;
    consumed_ = false;
}

/**
 * @brief Consume the food
 * 
 * Marks the food as consumed and prepares it for respawning.
 * 
 * @return true if food was successfully consumed
 * @return false if food was already consumed
 */
bool Food::consume() {
    if (consumed_) {
        return false;  // Already consumed
    }
    
    consumed_ = true;
    return true;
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
 * @brief Check if the food is currently consumed
 * 
 * @return true if food is consumed
 * @return false if food is available
 */
bool Food::isConsumed() const {
    return consumed_;
}

/**
 * @brief Set the position of the food
 * 
 * @param pos New food position
 */
void Food::setPosition(const Position& pos) {
    position_ = pos;
}