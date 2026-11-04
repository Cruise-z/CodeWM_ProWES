#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The map defines the playing area where the snake moves and food appears.
 * It provides methods to check boundaries and draw the game state.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * @param width Width of the game map (default: 20).
     * @param height Height of the game map (default: 20).
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position A pair representing the x and y coordinates to check.
     * @return True if the position is within the map, false otherwise.
     */
    bool isInBounds(std::pair<int, int> position) const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return The width of the map.
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return The height of the map.
     */
    int getHeight() const;

    /**
     * @brief Draws the current state of the map.
     * 
     * This method would typically output the map to the console or render it
     * to a graphics buffer. In this implementation, it's a placeholder.
     */
    void draw() const;

private:
    /// The width of the game map
    int width_;
    
    /// The height of the game map
    int height_;
};

#endif // MAP_H