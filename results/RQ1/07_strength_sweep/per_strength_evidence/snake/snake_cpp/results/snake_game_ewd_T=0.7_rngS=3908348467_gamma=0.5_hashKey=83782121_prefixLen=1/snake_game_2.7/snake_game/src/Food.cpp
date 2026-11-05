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
    : position_({DEFAULT_X, DEFAULT_Y})
    , available_(true) {
}

/**
 * @brief Generates a new food item at a random valid position.
 * 
 * Places the food at a location that does not overlap with the snake's body.
 * 
 * @param map Reference to the game map to ensure valid placement.
 * @param snake Reference to the snake to avoid placing food on top of it.
 */
void Food::generate(const Map& map, const Snake& snake) {
    std::random_device rd;
    std::mt19937 gen(rd());
    
    // Create a vector of all possible positions on the map
    std::vector<std::vector<int>> possible_positions;
    for (int x = 0; x < map.get_width(); ++x) {
        for (int y = 0; y < map.get_height(); ++y) {
            possible_positions.push_back({x, y});
        }
    }
    
    // Remove positions occupied by the snake
    auto snake_body = snake.get_head_position();
    possible_positions.erase(
        std::remove_if(possible_positions.begin(), possible_positions.end(),
            [&snake](const std::vector<int>& pos) {
                return pos[0] == snake.get_head_position()[0] && 
                       pos[1] == snake.get_head_position()[1];
            }),
        possible_positions.end()
    );
    
    // If there are no valid positions, we can't generate food
    if (possible_positions.empty()) {
        return;
    }
    
    // Choose a random position from valid ones
    std::uniform_int_distribution<> dis(0, static_cast<int>(possible_positions.size()) - 1);
    int index = dis(gen);
    position_ = possible_positions[index];
    available_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed, typically called when the snake eats it.
 */
void Food::consume() {
    available_ = false;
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
 * @brief Checks if the food is currently available (not consumed).
 * 
 * @return True if the food is available, false otherwise.
 */
bool Food::is_available() const {
    return available_;
}