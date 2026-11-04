#include "Food.h"
#include "Map.h"
#include <random>
#include <algorithm>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a random valid position on the game map.
 */
Food::Food() : consumed_(false) {
    // Initialize with invalid position, will be set by generate()
    position_ = {0, 0};
}

/**
 * @brief Generates new food at a random valid position.
 * 
 * Places the food at a location that does not overlap with the snake's body.
 * 
 * @param map Reference to the game map to ensure valid placement.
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
        
        // Check if position is within bounds
        if (!map.is_within_bounds(std::make_pair(new_position[0], new_position[1]))) {
            continue;
        }
        
        // Check if position collides with snake body
        bool collision_with_snake = false;
        for (const auto& segment : snake.get_head_position()) {
            if (segment == new_position[0] && 
                static_cast<size_t>(segment) == new_position[1]) {
                collision_with_snake = true;
                break;
            }
        }
        
        if (!collision_with_snake) {
            valid_position = true;
        }
    }
    
    position_ = new_position;
    consumed_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed, typically triggering the snake to grow.
 * After consumption, a new food item should be generated.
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
 * @return True if the food has been consumed, false otherwise.
 */
bool Food::is_consumed() const {
    return consumed_;
}