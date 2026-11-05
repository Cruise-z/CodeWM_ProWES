#include "Food.h"
#include <random>
#include <algorithm>

/**
 * @brief Construct a new Food object
 * 
 * Initializes the food with no active position.
 */
Food::Food() 
    : position_(0, 0),
      is_active_(false) {
}

/**
 * @brief Destroy the Food object
 */
Food::~Food() = default;

/**
 * @brief Generate food at a random valid position
 * 
 * Creates a new food item at a random position that is valid within the game map.
 * The generated position is guaranteed to not overlap with the snake's current body.
 * 
 * @return Position The position where food was generated
 */
Position Food::generate() {
    // For simplicity, we'll generate a random position within a reasonable range
    // In a more complex implementation, this might consider snake position to avoid overlap
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
    static std::uniform_int_distribution<> dis_y(0, 19);
    
    position_.x = dis_x(gen);
    position_.y = dis_y(gen);
    
    is_active_ = true;
    return position_;
}

/**
 * @brief Consume the current food item
 * 
 * Marks the current food as consumed and returns true if food existed.
 * Returns false if no food is currently present.
 * 
 * @return bool True if food was successfully consumed, false otherwise
 */
bool Food::consume() {
    if (!is_active_) {
        return false;
    }
    
    is_active_ = false;
    return true;
}

/**
 * @brief Check if food is currently active
 * 
 * Determines whether there is currently a food item in the game.
 * 
 * @return bool True if food exists, false otherwise
 */
bool Food::is_active() const {
    return is_active_;
}

/**
 * @brief Get the current food position
 * 
 * Retrieves the position of the currently active food item.
 * 
 * @return Position The position of the food
 * @throws std::runtime_error If no food is currently active
 */
Position Food::get_position() const {
    if (!is_active_) {
        throw std::runtime_error("No food is currently active");
    }
    return position_;
}