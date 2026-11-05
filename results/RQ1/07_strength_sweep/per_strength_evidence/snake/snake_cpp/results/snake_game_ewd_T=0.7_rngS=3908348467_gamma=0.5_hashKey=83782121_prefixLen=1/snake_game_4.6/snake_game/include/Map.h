#ifndef MAP_H
#define MAP_H

#include <vector>
#include <iostream>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing area, handles boundary checks,
 * and provides methods for drawing the game state.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with default dimensions.
     * 
     * Creates a game map with predefined width and height dimensions.
     */
    Map();

    /**
     * @brief Draws the current game state on the map.
     * 
     * Renders the map with all game elements (snake, food) visible.
     * This method would typically be called during each frame of the game loop.
     */
    void draw() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position A vector containing the x and y coordinates to check.
     * @return True if the position is within the map boundaries; false otherwise.
     */
    bool is_within_bounds(const std::vector<int>& position) const;

    /**
     * @brief Gets the width of the map.
     * 
     * @return The width of the game map in grid units.
     */
    int get_width() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return The height of the game map in grid units.
     */
    int get_height() const;

private:
    static const int DEFAULT_WIDTH = 20;   ///< Default width of the game map
    static const int DEFAULT_HEIGHT = 20;  ///< Default height of the game map
    int width_;                            ///< Current width of the game map
    int height_;                           ///< Current height of the game map
};

#endif // MAP_H