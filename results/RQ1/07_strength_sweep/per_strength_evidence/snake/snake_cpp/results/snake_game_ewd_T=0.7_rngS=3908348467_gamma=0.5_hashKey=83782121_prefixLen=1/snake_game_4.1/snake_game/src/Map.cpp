#include "Map.h"
#include <iostream>

/**
 * @brief Constructs a new Map instance with default dimensions.
 * 
 * Creates a game map with standard width and height.
 */
Map::Map() 
    : width_(DEFAULT_WIDTH)
    , height_(DEFAULT_HEIGHT) {
}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
Map::Map(int width, int height) 
    : width_(width)
    , height_(height) {
}

/**
 * @brief Draws the current game state on the map.
 * 
 * This method renders the map along with any game elements (snake, food)
 * that need to be displayed. Implementation may vary depending on the 
 * display system being used.
 */
void Map::draw() const {
    // For simplicity in this basic implementation, we'll just print a basic grid
    // In a real implementation, this would interface with a graphics library
    
    // Print top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << "\n";
    
    // Print map contents
    for (int y = 0; y < height_; ++y) {
        std::cout << "|";  // Left border
        
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space for now
        }
        
        std::cout << "|\n";  // Right border and newline
    }
    
    // Print bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << "\n";
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position A vector containing the x and y coordinates to check.
 * @return True if the position is inside the map, false otherwise.
 */
bool Map::is_within_bounds(const std::vector<int>& position) const {
    if (position.size() < 2) {
        return false;
    }
    
    int x = position[0];
    int y = position[1];
    
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Checks if a given position collides with the map boundaries.
 * 
 * @param position A vector containing the x and y coordinates to check.
 * @return True if the position is outside the map boundaries, false otherwise.
 */
bool Map::is_out_of_bounds(const std::vector<int>& position) const {
    return !is_within_bounds(position);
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
 * @brief Checks if two positions are adjacent (including diagonally).
 * 
 * @param pos1 First position to compare.
 * @param pos2 Second position to compare.
 * @return True if the positions are adjacent, false otherwise.
 */
bool Map::are_adjacent(const std::vector<int>& pos1, const std::vector<int>& pos2) const {
    if (pos1.size() < 2 || pos2.size() < 2) {
        return false;
    }
    
    int dx = abs(pos1[0] - pos2[0]);
    int dy = abs(pos1[1] - pos2[1]);
    
    // Positions are adjacent if they are at most 1 unit apart in both directions
    return (dx <= 1 && dy <= 1);
}