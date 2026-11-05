#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map and its boundaries
 * 
 * The game map defines the playing area and provides methods to check
 * if positions are within the boundaries.
 */
class Map {
private:
    /// Width of the game map
    static constexpr int width_ = 20;
    
    /// Height of the game map
    static constexpr int height_ = 20;

public:
    /**
     * @brief Construct a new Map object
     * 
     * Initializes the map with default dimensions.
     */
    Map();
    
    /**
     * @brief Destroy the Map object
     */
    ~Map() = default;
    
    /**
     * @brief Check if a given position is within the map boundaries
     * 
     * @param position The position to check as a pair of integers (x, y)
     * @return true if the position is within the map boundaries, false otherwise
     */
    bool isWithinBounds(const std::pair<int, int>& position) const;
    
    /**
     * @brief Get the width of the map
     * 
     * @return The width of the game map
     */
    static constexpr int getWidth();
    
    /**
     * @brief Get the height of the map
     * 
     * @return The height of the game map
     */
    static constexpr int getHeight();
    
    /**
     * @brief Draw the map (placeholder for rendering functionality)
     * 
     * This method could be implemented to render the map to a display
     * or output it to console for debugging purposes.
     */
    void draw() const;
};

#endif // MAP_H