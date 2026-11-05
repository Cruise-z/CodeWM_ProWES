#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The map defines the playing area where the snake moves and where food appears.
 * It provides methods to draw the map and check boundaries.
 */
class Map {
public:
    /**
     * @brief Default constructor for Map.
     * 
     * Initializes the map with default dimensions.
     */
    Map();

    /**
     * @brief Constructor for Map with custom dimensions.
     * 
     * @param width The width of the map.
     * @param height The height of the map.
     */
    Map(int width, int height);

    /**
     * @brief Draws the current state of the map.
     * 
     * This method renders the map with all game elements (snake, food) visible.
     * Implementation depends on the rendering system used.
     */
    void draw() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position The (x, y) coordinates to check.
     * @return True if the position is within the map, false otherwise.
     */
    bool isInBounds(std::pair<int, int> position) const;

    /**
     * @brief Gets the width of the map.
     * 
     * @return The width of the map.
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return The height of the map.
     */
    int getHeight() const;

private:
    /**
     * @brief The width of the game map.
     */
    int width_;

    /**
     * @brief The height of the game map.
     */
    int height_;
};

#endif // MAP_H