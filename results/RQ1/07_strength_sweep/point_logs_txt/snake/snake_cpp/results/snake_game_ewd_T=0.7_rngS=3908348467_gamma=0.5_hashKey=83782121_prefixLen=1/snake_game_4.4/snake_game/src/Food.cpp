#include "Food.h"
#include "Map.h"
#include "Snake.h"
#include <random>
#include <algorithm>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position.
 */
Food::Food()
    : position_({5, 5})
    , consumed_(false) {
}

/**
 * @brief Generates new food at a random valid position on the map.
 * 
 * The generated position will not overlap with any existing snake segments.
 * 
 * @param map Reference to the game map to ensure valid placement.
 * @param snake Reference to the snake to avoid placing food on top of it.
 */
void Food::generate(const Map& map, const Snake& snake) {
    // Create a list of all possible positions on the map
    std::vector<std::vector<int>> available_positions;
    
    for (int x = 0; x < map.get_width(); ++x) {
        for (int y = 0; y < map.get_height(); ++y) {
            available_positions.push_back({x, y});
        }
    }
    
    // Remove positions occupied by the snake
    const auto& snake_body = snake.get_head_position();
    available_positions.erase(
        std::remove_if(available_positions.begin(), available_positions.end(),
            [&snake_body](const std::vector<int>& pos) {
                return pos[0] == snake_body[0] && pos[1] == snake_body[1];
            }),
        available_positions.end()
    );
    
    // If there are available positions, pick one randomly
    if (!available_positions.empty()) {
        std::random_device rd;
        std::mt19937 gen(rd());
        std::uniform_int_distribution<> dis(0, static_cast<int>(available_positions.size()) - 1);
        
        position_ = available_positions[dis(gen)];
        consumed_ = false;
    } else {
        // If no positions are available, just place at a default location
        position_ = {5, 5};
        consumed_ = false;
    }
}

/**
 * @brief Handles the consumption of food by the snake.
 * 
 * Marks the food as consumed, typically triggering regeneration of new food.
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