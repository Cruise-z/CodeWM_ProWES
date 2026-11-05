#include "Food.h"
#include "Map.h"
#include "Snake.h"
#include <random>
#include <algorithm>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a random position on the map.
 */
Food::Food() 
    : position_({0, 0})
    , active_(false) {
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * Places the food at a location that does not overlap with the snake's body.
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
        
        // Check if the position is within bounds
        if (!map.is_within_bounds(new_position)) {
            continue;
        }
        
        // Check if the position collides with map boundaries
        if (map.is_boundary_collision(new_position)) {
            continue;
        }
        
        // Check if the position collides with any snake segment
        bool collision_with_snake = false;
        const auto snake_body = snake.get_head_position();
        if (new_position[0] == snake_body[0] && new_position[1] == snake_body[1]) {
            collision_with_snake = true;
        }
        
        if (!collision_with_snake) {
            valid_position = true;
        }
    }
    
    position_ = new_position;
    active_ = true;
}

/**
 * @brief Consumes the food, removing it from the game.
 * 
 * Called when the snake eats the food. The food is removed from its current position.
 */
void Food::consume() {
    active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return A vector containing the x and y coordinates of the food.
 */
std::vector<int> Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if food is currently active (exists on the map).
 * 
 * @return True if the food exists, false otherwise.
 */
bool Food::is_active() const {
    return active_;
}