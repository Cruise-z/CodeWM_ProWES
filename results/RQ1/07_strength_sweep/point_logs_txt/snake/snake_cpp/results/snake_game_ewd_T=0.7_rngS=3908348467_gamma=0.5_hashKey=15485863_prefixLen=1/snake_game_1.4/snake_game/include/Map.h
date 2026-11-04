#ifndef MAP_H
#define MAP_H

#include <vector>

/**
 * @brief Represents the game map and its boundaries.
 * The map defines the playing area where the snake moves and food appears.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * @param width The width of the game map.
     * @param height The height of the game map.
     */
    Map(int width, int height);

    /**
     * @brief Gets the width of the game map.
     * @return The width as an integer.
     */
    int GetWidth() const;

    /**
     * @brief Gets the height of the game map.
     * @return The height as an integer.
     */
    int GetHeight() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * @param x The x-coordinate to check.
     * @param y The y-coordinate to check.
     * @return True if the position is within the map, false otherwise.
     */
    bool IsWithinBounds(int x, int y) const;

    /**
     * @brief Draws the game map (placeholder for UI rendering).
     */
    void Draw() const;

private:
    int width_;   ///< Width of the game map
    int height_;  ///< Height of the game map
};

#endif // MAP_H