#include "Food.h"
#include <random>

/**
 * @brief Construct a new Food object.
 * 
 * Initializes the food with a default position.
 */
Food::Food()
    : position_(Point(0, 0)),
      consumed_(true) {  // Start as consumed so it gets generated on first run
}

/**
 * @brief Generate food at a random position within the map boundaries.
 * 
 * @param map Reference to the game map to determine valid positions
 */
void Food::generate(const Map& map) {
    // Create random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<> y_dist(0, map.getHeight() - 1);
    
    // Generate random position
    int x = x_dist(gen);
    int y = y_dist(gen);
    
    // Set the food position
    position_ = Point(x, y);
    consumed_ = false;
}

/**
 * @brief Consume the current food.
 * 
 * Marks the food as consumed. The actual removal of food from the game
 * is handled by the game orchestration logic.
 */
void Food::consume() {
    consumed_ = true;
}

/**
 * @brief Get the current position of the food.
 * 
 * @return Point representing the food position
 */
Point Food::getPosition() const {
    return position_;
}

/**
 * @brief Set the position of the food.
 * 
 * @param position New food position
 */
void Food::setPosition(const Point& position) {
    position_ = position;
}

/**
 * @brief Check if the food is currently consumed.
 * 
 * @return true if food is consumed, false otherwise
 */
bool Food::isConsumed() const {
    return consumed_;
}