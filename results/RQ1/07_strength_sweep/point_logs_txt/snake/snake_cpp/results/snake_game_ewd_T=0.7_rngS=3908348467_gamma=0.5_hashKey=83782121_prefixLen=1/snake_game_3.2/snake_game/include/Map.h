#ifndef MAP_H
#define MAP_H

#include <vector>
#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playable area of the game, including its dimensions
 * and boundary constraints. It provides methods for drawing the map and validating
 * positions within the game space.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * Creates a game map with the given width and height. The map is initialized
     * with default dimensions if none are provided.
     * 
     * @param width The width of the game map (default: 20)
     * @param height The height of the game map (default: 20)
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Draws the current state of the game map.
     * 
     * Renders the map to the console or output device, showing boundaries and
     * any game elements currently on the map.
     */
    void draw() const;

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
     * @brief Checks if a given position is within the map boundaries.
     * 
     * Validates whether a coordinate pair falls within the playable area
     * of the game map.
     * 
     * @param position A pair containing x and y coordinates to validate
     * @return True if the position is within bounds, false otherwise
     */
    bool is_within_bounds(const std::pair<int, int>& position) const;

    /**
     * @brief Checks if a given position is occupied by a wall.
     * 
     * Determines whether a specific coordinate represents a boundary wall
     * that cannot be traversed by the snake.
     * 
     * @param position A pair containing x and y coordinates to check
     * @return True if the position is a wall, false otherwise
     */
    bool is_wall(const std::pair<int, int>& position) const;

private:
    int width_;     ///< Width of the game map in grid units
    int height_;    ///< Height of the game map in grid units
    
    static const char WALL_CHAR = '#';     ///< Character used to represent walls when drawing
    static const char EMPTY_CHAR = '.';    ///< Character used to represent empty spaces when drawing
};

#endif // MAP_H