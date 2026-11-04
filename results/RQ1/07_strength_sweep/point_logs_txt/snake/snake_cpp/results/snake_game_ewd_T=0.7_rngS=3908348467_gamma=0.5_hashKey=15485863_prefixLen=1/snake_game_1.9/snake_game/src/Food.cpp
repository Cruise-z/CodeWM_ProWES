#include "Food.h"
#include <random>

/**
 * @brief Construct a new Food object
 * 
 * Initializes the food at a default position.
 */
Food::Food() : position_(0, 0), available_(false) {}

/**
 * @brief Generate new food at a random position
 * 
 * Places the food at a random valid position on the game map,
 * ensuring it doesn't overlap with the snake's body.
 * 
 * @param map_width Width of the game map
 * @param map_height Height of the game map
 * @param snake Current snake object to avoid overlapping positions
 */
void Food::generate(std::uint32_t map_width, std::uint32_t map_height, const Snake& snake) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<std::uint32_t> x_dist(0, map_width - 1);
    std::uniform_int_distribution<std::uint32_t> y_dist(0, map_height - 1);
    
    Position new_position;
    bool valid_position = false;
    
    // Keep generating positions until we find a valid one
    while (!valid_position) {
        new_position = Position(x_dist(gen), y_dist(gen));
        valid_position = true;
        
        // Check if the position overlaps with snake body
        for (const auto& segment : snake.getBody()) {
            if (segment.x == new_position.x && segment.y == new_position.y) {
                valid_position = false;
                break;
            }
        }
    }
    
    position_ = new_position;
    available_ = true;
}

/**
 * @brief Consume the food
 * 
 * Marks the food as consumed. In a real implementation this might
 * trigger regeneration or other side effects.
 */
void Food::consume() {
    available_ = false;
}

/**
 * @brief Get the current position of the food
 * 
 * @return Position of the food
 */
Position Food::getPosition() const {
    return position_;
}

/**
 * @brief Check if food is currently available
 * 
 * @return true if food exists, false otherwise
 */
bool Food::isAvailable() const {
    return available_;
}

/**
 * @brief Set the position of the food
 * 
 * @param position New food position
 */
void Food::setPosition(const Position& position) {
    position_ = position;
}