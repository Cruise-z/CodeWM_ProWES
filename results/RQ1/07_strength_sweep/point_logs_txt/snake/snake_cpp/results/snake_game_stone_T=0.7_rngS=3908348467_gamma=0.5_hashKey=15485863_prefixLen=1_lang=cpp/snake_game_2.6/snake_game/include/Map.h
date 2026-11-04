#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The map defines the playing area where the snake moves and where food appears.
 * It provides methods to check boundaries and draw the game state.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * @param width The width of the map in cells.
     * @param height The height of the map in cells.
     */
    Map(int width, int height);

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position The position to check as a pair of integers (x, y).
     * @return true if the position is within the map, false otherwise.
     */
    bool isInBounds(const std::pair<int, int>& position) const;

    /**
     * @brief Gets the width of the map.
     * 
     * @return The width of the map in cells.
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return The height of the map in cells.
     */
    int getHeight() const;

    /**
     * @brief Draws the current state of the map.
     * 
     * This method is responsible for rendering the map, including boundaries
     * and any game elements like the snake and food.
     */
    void draw() const;

private:
    /// The width of the map in cells
    int width_;

    /// The height of the map in cells
    int height_;
};

#endif // MAP_H