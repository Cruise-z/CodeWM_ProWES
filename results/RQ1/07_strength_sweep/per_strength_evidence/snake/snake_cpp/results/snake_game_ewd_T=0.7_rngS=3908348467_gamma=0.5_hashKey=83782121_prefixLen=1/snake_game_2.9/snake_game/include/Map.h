#ifndef MAP_H
#define MAP_H

#include <vector>
#include <utility>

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
     * Creates a game map with standard width and height.
     */
    Map();

    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * @param width The width of the game map.
     * @param height The height of the game map.
     */
    Map(int width, int height);

    /**
     * @brief Draws the current game state on the map.
     * 
     * Renders the map with all game elements (snake, food) visible.
     */
    void draw() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position A vector containing the x and y coordinates to check.
     * @return True if the position is within the map, false otherwise.
     */
    bool is_within_bounds(const std::vector<int>& position) const;

    /**
     * @brief Checks if a given position collides with the map boundaries.
     * 
     * @param position A vector containing the x and y coordinates to check.
     * @return True if the position is outside the map boundaries, false otherwise.
     */
    bool is_boundary_collision(const std::vector<int>& position) const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return The width of the map in cells.
     */
    int get_width() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return The height of the map in cells.
     */
    int get_height() const;

    /**
     * @brief Gets the center position of the map.
     * 
     * @return A vector containing the x and y coordinates of the map center.
     */
    std::vector<int> get_center() const;

private:
    int width_;   ///< Width of the game map in cells
    int height_;  ///< Height of the game map in cells
    static const int DEFAULT_WIDTH = 20;   ///< Default map width
    static const int DEFAULT_HEIGHT = 20;  ///< Default map height
};

#endif // MAP_H