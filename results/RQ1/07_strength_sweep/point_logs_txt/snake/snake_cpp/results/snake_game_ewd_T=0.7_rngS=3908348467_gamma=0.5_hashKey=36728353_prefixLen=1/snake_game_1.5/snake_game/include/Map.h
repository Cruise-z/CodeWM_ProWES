#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing area for the snake game, including
 * its dimensions and boundary constraints. It provides methods for drawing
 * the map and checking if positions are within the valid game area.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object with specified dimensions.
     * 
     * Initializes the map with given width and height. The map boundaries
     * are defined such that valid coordinates range from (0,0) to (width-1, height-1).
     * 
     * @param width The width of the game map.
     * @param height The height of the game map.
     */
    Map(int width, int height);

    /**
     * @brief Get the width of the game map.
     * 
     * @return int The width of the map.
     */
    int getWidth() const;

    /**
     * @brief Get the height of the game map.
     * 
     * @return int The height of the map.
     */
    int getHeight() const;

    /**
     * @brief Check if a given position is within the map boundaries.
     * 
     * Determines whether a specified coordinate falls within the valid
     * playing area of the map.
     * 
     * @param position The position to check as x,y coordinates.
     * @return true if the position is within the map boundaries, false otherwise.
     */
    bool isValidPosition(const std::pair<int, int>& position) const;

    /**
     * @brief Draw the current state of the map.
     * 
     * Renders the map with its boundaries. This method is intended for
     * visualization purposes and may be extended to show other elements
     * like the snake and food in a graphical implementation.
     */
    void draw() const;

private:
    int width_;     ///< Width of the game map
    int height_;    ///< Height of the game map
};

#endif // MAP_H