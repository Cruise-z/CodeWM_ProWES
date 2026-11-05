#include "Map.h"
#include <iostream>

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * Creates a game map with the given width and height. The map is initialized
 * with default dimensions if none are provided.
 * 
 * @param width The width of the game map (default: 20)
 * @param height The height of the game map (default: 20)
 */
Map::Map(int width, int height) 
    : width_(width)
    , height_(height) {
}

/**
 * @brief Draws the current state of the game map.
 * 
 * Renders the map to the console or output device, showing boundaries and
 * any game elements currently on the map.
 */
void Map::draw() const {
    // Draw top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << WALL_CHAR;
    }
    std::cout << "\n";
    
    // Draw middle section
    for (int y = 0; y < height_; ++y) {
        std::cout << WALL_CHAR;  // Left border
        
        for (int x = 0; x < width_; ++x) {
            std::cout << EMPTY_CHAR;  // Empty space
        }
        
        std::cout << WALL_CHAR;  // Right border
        std::cout << "\n";
    }
    
    // Draw bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << WALL_CHAR;
    }
    std::cout << "\n";
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return The width of the map in grid units.
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return The height of the map in grid units.
 */
int Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * Validates whether a coordinate pair falls within the playable area
 * of the game map.
 * 
 * @param position A pair containing x and y coordinates to validate
 * @return True if the position is within bounds, false otherwise
 */
bool Map::is_within_bounds(const std::pair<int, int>& position) const {
    return position.first >= 0 && 
           position.first < width_ &&
           position.second >= 0 && 
           position.second < height_;
}

/**
 * @brief Checks if a given position is occupied by a wall.
 * 
 * Determines whether a specific coordinate represents a boundary wall
 * that cannot be traversed by the snake.
 * 
 * @param position A pair containing x and y coordinates to check
 * @return True if the position is a wall, false otherwise
 */
bool Map::is_wall(const std::pair<int, int>& position) const {
    // Walls are at the borders of the map
    return position.first == 0 || 
           position.first == width_ - 1 ||
           position.second == 0 || 
           position.second == height_ - 1;
}