#ifndef MAP_H
#define MAP_H

#include <cstdint>

/**
 * Represents the game map boundaries and dimensions.
 * Handles map-related operations such as drawing and boundary checking.
 */
class Map {
public:
    /**
     * Constructs a new Map instance.
     * Initializes the map with specified width and height.
     * 
     * @param width  The width of the game map
     * @param height The height of the game map
     */
    Map(uint32_t width = 20, uint32_t height = 20);

    /**
     * Gets the width of the game map.
     * 
     * @return The width of the map
     */
    uint32_t getWidth() const;

    /**
     * Gets the height of the game map.
     * 
     * @return The height of the map
     */
    uint32_t getHeight() const;

    /**
     * Checks if a given position is within the map boundaries.
     * 
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return True if the position is within the map, false otherwise
     */
    bool isInBounds(int32_t x, int32_t y) const;

    /**
     * Checks if a given position is within the map boundaries.
     * 
     * @param position The position to check
     * @return True if the position is within the map, false otherwise
     */
    bool isInBounds(const Position& position) const;

    /**
     * Draws the current game map.
     * Renders the map boundaries to the screen.
     */
    void draw() const;

private:
    /**
     * The width of the game map.
     */
    uint32_t width_;

    /**
     * The height of the game map.
     */
    uint32_t height_;
};

#endif // MAP_H