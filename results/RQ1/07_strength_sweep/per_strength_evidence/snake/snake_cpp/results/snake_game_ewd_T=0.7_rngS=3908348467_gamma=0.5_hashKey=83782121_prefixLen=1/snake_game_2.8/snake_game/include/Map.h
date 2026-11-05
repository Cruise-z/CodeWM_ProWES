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
     * @brief Draws the current state of the game map.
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
     * @return The width of the map in grid units.
     */
    int get_width() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return The height of the map in grid units.
     */
    int get_height() const;

    /**
     * @brief Checks if a given position is occupied by an obstacle.
     * 
     * @param position A vector containing the x and y coordinates to check.
     * @return True if the position is an obstacle, false otherwise.
     */
    bool is_obstacle(const std::vector<int>& position) const;

private:
    int width_;     ///< Width of the game map
    int height_;    ///< Height of the game map
    std::vector<std::vector<bool>> obstacles_;  ///< Grid representing obstacle positions
};

#endif // MAP_H