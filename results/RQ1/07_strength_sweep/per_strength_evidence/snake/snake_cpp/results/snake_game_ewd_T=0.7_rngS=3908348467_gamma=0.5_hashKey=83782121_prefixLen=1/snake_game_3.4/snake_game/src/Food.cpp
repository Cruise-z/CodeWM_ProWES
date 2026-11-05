#include "Food.h"
#include "Map.h"
#include "Snake.h"
#include <random>
#include <algorithm>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a default position.
 */
Food::Food()
    : position_({0, 0})
    , active_(false) {
}

/**
 * @brief Generates new food at a random valid position on the map.
 * 
 * Places the food at a location that does not overlap with the snake's body.
 * 
 * @param map Reference to the game map to ensure valid placement.
 * @param snake Reference to the snake to avoid placing food on top of it.
 */
void Food::generate(const Map& map, const Snake& snake) {
    // Create a list of all possible positions on the map
    std::vector<std::pair<int, int>> available_positions;
    
    for (int x = 0; x < map.get_width(); ++x) {
        for (int y = 0; y < map.get_height(); ++y) {
            available_positions.emplace_back(x, y);
        }
    }
    
    // Remove positions occupied by the snake
    const auto snake_body = snake.get_head_position();
    available_positions.erase(
        std::remove_if(available_positions.begin(), available_positions.end(),
            [&snake_body](const std::pair<int, int>& pos) {
                return pos.first == snake_body[0] && pos.second == snake_body[1];
            }),
        available_positions.end()
    );
    
    if (available_positions.empty()) {
        // No valid positions - this shouldn't happen in normal gameplay
        return;
    }
    
    // Choose a random position from available positions
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis(0, static_cast<int>(available_positions.size()) - 1);
    
    const auto& selected_pos = available_positions[dis(gen)];
    position_ = {selected_pos.first, selected_pos.second};
    active_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed, typically called when the snake eats it.
 * After consumption, the food should be regenerated.
 */
void Food::consume() {
    active_ = false;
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
 * @brief Checks if food is currently active (i.e., not consumed).
 * 
 * @return True if the food exists and hasn't been consumed; false otherwise.
 */
bool Food::is_active() const {
    return active_;
}