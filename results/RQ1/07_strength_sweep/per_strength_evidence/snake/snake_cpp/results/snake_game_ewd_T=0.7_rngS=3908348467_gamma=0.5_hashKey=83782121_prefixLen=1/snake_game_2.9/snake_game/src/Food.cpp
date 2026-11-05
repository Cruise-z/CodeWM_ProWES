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
    
    // Create a vector of all possible positions on the map
    std::vector<std::vector<int>> available_positions;
    
    for (int x = 0; x < map.get_width(); ++x) {
        for (int y = 0; y < map.get_height(); ++y) {
            available_positions.push_back({x, y});
        }
    }
    
    // Remove positions occupied by the snake
    const auto snake_body = snake.get_head_position();
    available_positions.erase(
        std::remove_if(available_positions.begin(), available_positions.end(),
            [&snake_body](const std::vector<int>& pos) {
                return pos[0] == snake_body[0] && pos[1] == snake_body[1];
            }),
        available_positions.end()
    );
    
    // If no valid positions remain, don't place food
    if (available_positions.empty()) {
        active_ = false;
        return;
    }
    
    // Choose a random position from available positions
    std::uniform_int_distribution<> dis(0, static_cast<int>(available_positions.size()) - 1);
    int index = dis(gen);
    position_ = available_positions[index];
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