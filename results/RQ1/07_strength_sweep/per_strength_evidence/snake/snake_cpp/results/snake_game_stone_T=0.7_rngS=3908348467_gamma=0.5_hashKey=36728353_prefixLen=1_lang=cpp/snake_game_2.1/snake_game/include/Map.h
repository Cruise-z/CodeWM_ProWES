#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map with boundaries
 * 
 * Manages the game map dimensions and provides functionality for checking
 * if positions are within the map boundaries
 */
class Map {
public:
    /**
     * @brief Construct a new Map object
     * 
     * Initializes the map with specified width and height
     * 
     * @param width Width of the map (default: 20)
     * @param height Height of the map (default: 20)
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Get the width of the map
     * 
     * @return int Width of the map
     */
    int getWidth() const;

    /**
     * @brief Get the height of the map
     * 
     * @return int Height of the map
     */
    int getHeight() const;

    /**
     * @brief Check if a given position is within the map boundaries
     * 
     * @param position Position to check
     * @return true if position is within boundaries
     * @return false if position is outside boundaries
     */
    bool isInBounds(const std::pair<int, int>& position) const;

    /**
     * @brief Draw the map (placeholder for rendering)
     * 
     * This function could be implemented to render the map to console or graphics
     */
    void draw() const;

private:
    /** @brief Width of the game map */
    int width_;

    /** @brief Height of the game map */
    int height_;
};

#endif // MAP_H