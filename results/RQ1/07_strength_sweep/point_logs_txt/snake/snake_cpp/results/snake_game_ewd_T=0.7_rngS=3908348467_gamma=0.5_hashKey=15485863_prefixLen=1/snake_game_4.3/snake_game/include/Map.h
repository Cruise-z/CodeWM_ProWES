#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class handles the game world boundaries and provides
 * functionality for drawing the game map.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with specified dimensions.
     * 
     * @param width The width of the game map
     * @param height The height of the game map
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Draws the game map.
     * 
     * Renders the game map to the console or other output device.
     * This is a simple placeholder implementation.
     */
    void draw() const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return The width of the map
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return The height of the map
     */
    int getHeight() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position The position to check
     * @return True if the position is within the map, false otherwise
     */
    bool isInBounds(const std::pair<int, int>& position) const;

private:
    // The width of the game map
    int width_;
    
    // The height of the game map
    int height_;
};

#endif // MAP_H