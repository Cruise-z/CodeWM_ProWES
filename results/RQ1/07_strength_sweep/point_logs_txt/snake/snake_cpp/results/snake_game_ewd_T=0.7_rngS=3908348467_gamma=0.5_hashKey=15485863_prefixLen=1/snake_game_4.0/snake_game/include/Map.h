#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class handles the game map dimensions and drawing logic.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with the specified width and height.
     * 
     * @param width The width of the game map
     * @param height The height of the game map
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Draws the game map.
     * 
     * Renders the game map to the console or other output device.
     */
    void draw() const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return The width of the game map
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return The height of the game map
     */
    int getHeight() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position The position to check as a pair of integers (x, y)
     * @return true if the position is within the map boundaries, false otherwise
     */
    bool isInBounds(const std::pair<int, int>& position) const;

private:
    int width_;     ///< Width of the game map
    int height_;    ///< Height of the game map
    static constexpr int DEFAULT_WIDTH = 20;    ///< Default map width
    static constexpr int DEFAULT_HEIGHT = 20;   ///< Default map height
};

#endif // MAP_H