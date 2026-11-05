#include "Food.h"
#include <random>

/**
 * @brief Construct a new Food object
 */
Food::Food() : consumed_(true) {
    // Food is initially consumed (no valid position until generated)
}

/**
 * @brief Generate new food at a random position
 * 
 * This method places food at a random position on the game map
 * that does not overlap with the snake's body.
 * 
 * @param snake Reference to the snake object to avoid overlapping
 * @param map_width Width of the game map
 * @param map_height Height of the game map
 */
void Food::generate(const Snake& snake, int map_width, int map_height) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, map_width - 1);
    std::uniform_int_distribution<> y_dist(0, map_height - 1);
    
    // Get snake body positions for collision checking
    auto snake_body = snake.getBody();
    
    // Keep generating until we find a non-overlapping position
    bool valid_position = false;
    while (!valid_position) {
        // Generate random coordinates
        int x = x_dist(gen);
        int y = y_dist(gen);
        
        // Check if this position overlaps with snake body
        valid_position = true;
        for (const auto& segment : snake_body) {
            if (segment.x == x && segment.y == y) {
                valid_position = false;
                break;
            }
        }
        
        // If valid, set position and mark as not consumed
        if (valid_position) {
            position_ = {x, y};
            consumed_ = false;
        }
    }
}

/**
 * @brief Consume the food
 * 
 * This method marks the food as consumed and prepares it for
 * regeneration.
 */
void Food::consume() {
    consumed_ = true;
}

/**
 * @brief Get the current position of the food
 * @return Position of the food
 */
std::pair<int, int> Food::getPosition() const {
    return position_;
}

/**
 * @brief Check if food is currently consumed
 * @return True if food is consumed, false otherwise
 */
bool Food::isConsumed() const {
    return consumed_;
}

/**
 * @brief Set the position of the food
 * @param pos New position for the food
 */
void Food::setPosition(const std::pair<int, int>& pos) {
    position_ = pos;
    consumed_ = false;
}