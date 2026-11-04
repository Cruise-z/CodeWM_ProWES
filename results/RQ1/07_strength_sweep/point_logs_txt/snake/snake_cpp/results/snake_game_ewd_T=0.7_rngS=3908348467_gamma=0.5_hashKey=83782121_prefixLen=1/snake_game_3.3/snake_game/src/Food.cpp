#include "Food.h"
#include "Map.h"
#include "Snake.h"
#include <random>
#include <algorithm>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position on the map.
 */
Food::Food() : consumed_(false) {
    // Initialize with a default position
    position_ = {0, 0};
}

/**
 * @brief Generates new food at a random valid position on the map.
 * 
 * Ensures the new food position does not overlap with the snake's body.
 * 
 * @param map Reference to the game map to determine valid positions.
 * @param snake Reference to the snake to avoid placing food on top of it.
 */
void Food::generate(const Map& map, const Snake& snake) {
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> width_dist(0, map.get_width() - 1);
    std::uniform_int_distribution<> height_dist(0, map.get_height() - 1);
    
    bool valid_position = false;
    std::vector<int> new_position;
    
    while (!valid_position) {
        new_position = {width_dist(gen), height_dist(gen)};
        valid_position = true;
        
        // Check if the new position overlaps with the snake's body
        for (const auto& segment : snake.get_head_position()) {
            if (segment == new_position[0] && segment == new_position[1]) {
                valid_position = false;
                break;
            }
        }
    }
    
    position_ = new_position;
    consumed_ = false;
}

/**
 * @brief Handles the consumption of food by the snake.
 * 
 * Marks the food as consumed and prepares for generating new food.
 */
void Food::consume() {
    consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return A vector containing the x and y coordinates of the food item.
 */
std::vector<int> Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return True if the food has been eaten, false otherwise.
 */
bool Food::is_consumed() const {
    return consumed_;
}