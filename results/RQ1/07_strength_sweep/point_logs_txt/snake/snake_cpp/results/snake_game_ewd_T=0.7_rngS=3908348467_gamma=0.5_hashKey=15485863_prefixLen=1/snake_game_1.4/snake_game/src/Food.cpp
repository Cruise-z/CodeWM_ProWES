#include "Food.h"
#include <random>

/**
 * @brief Constructs a new Food instance.
 */
Food::Food() 
    : position_({0, 0}),
      consumed_(true) {  // Initially marked as consumed
}

/**
 * @brief Generates food at a random position within the given map dimensions.
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
void Food::Generate(int width, int height) {
    // Create random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, width - 1);
    std::uniform_int_distribution<> dis_y(0, height - 1);
    
    // Generate random position
    position_ = {dis_x(gen), dis_y(gen)};
    consumed_ = false;
}

/**
 * @brief Consumes the food, typically called when the snake eats it.
 */
void Food::Consume() {
    consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * @return The position as a vector of integers [x, y].
 */
std::vector<int> Food::GetPosition() const {
    return position_;
}

/**
 * @brief Checks if the food is currently active (not consumed).
 * @return True if the food is active, false otherwise.
 */
bool Food::IsConsumed() const {
    return consumed_;
}