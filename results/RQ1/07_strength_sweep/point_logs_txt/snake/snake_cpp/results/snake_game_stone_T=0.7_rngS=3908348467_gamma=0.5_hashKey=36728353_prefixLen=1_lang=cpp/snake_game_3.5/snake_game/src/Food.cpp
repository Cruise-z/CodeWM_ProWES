#include "Food.h"
#include <random>

// Default constructor initializes food as inactive
Food::Food() : position_{0, 0}, active_(false) {}

/**
 * Generates food at a random position on the map
 * @param map The game map where food should be generated
 */
void Food::generate(const Map& map) {
    // Seed the random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Create distributions for x and y coordinates
    std::uniform_int_distribution<> x_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<> y_dist(0, map.getHeight() - 1);
    
    // Generate random position
    position_.x = static_cast<int16_t>(x_dist(gen));
    position_.y = static_cast<int16_t>(y_dist(gen));
    
    // Mark food as active
    active_ = true;
}

/**
 * Consumes the food (moves it to a new location)
 * @param map The game map
 */
void Food::consume(const Map& map) {
    // Generate new food position when consumed
    generate(map);
}

/**
 * Gets the current position of the food
 * @return The food position
 */
Position Food::getPosition() const {
    return position_;
}

/**
 * Checks if food is currently active (exists on the map)
 * @return True if food exists, false otherwise
 */
bool Food::isActive() const {
    return active_;
}