#include "Food.h"
#include <random>

/**
 * @brief Constructs a new Food object.
 */
Food::Food() 
    : position_(0, 0)
    , available_(false) {
}

/**
 * @brief Generates new food at a random position on the map.
 * @param map_width Width of the game map.
 * @param map_height Height of the game map.
 * @param snake Reference to the snake to avoid placing food on it.
 */
void Food::generate(uint16_t map_width, uint16_t map_height, const Snake& snake) {
    // Initialize random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, map_width - 1);
    std::uniform_int_distribution<> dis_y(0, map_height - 1);
    
    // Generate random position until it's not on the snake
    Point new_position;
    bool valid_position = false;
    
    while (!valid_position) {
        new_position = Point(static_cast<int16_t>(dis_x(gen)), static_cast<int16_t>(dis_y(gen)));
        
        // Check if the generated position is not occupied by the snake
        valid_position = true;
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
 * @brief Consumes the food, returning true if successfully consumed.
 * @return True if food was consumed, false otherwise.
 */
bool Food::consume() {
    if (available_) {
        available_ = false;
        return true;
    }
    return false;
}

/**
 * @brief Sets the position of the food.
 * @param position The new position for the food.
 */
void Food::setPosition(const Point& position) {
    position_ = position;
    available_ = true;
}

/**
 * @brief Gets the current position of the food.
 * @return The position of the food.
 */
Point Food::getPosition() const {
    return position_;
}

/**
 * @brief Checks if food is currently available.
 * @return True if food exists, false otherwise.
 */
bool Food::isAvailable() const {
    return available_;
}