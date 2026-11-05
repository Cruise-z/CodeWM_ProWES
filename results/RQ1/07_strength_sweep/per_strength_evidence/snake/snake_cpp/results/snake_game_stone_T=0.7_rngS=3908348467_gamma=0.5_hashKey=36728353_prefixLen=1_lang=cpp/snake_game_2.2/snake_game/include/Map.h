#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing area for the snake game, including
 * its dimensions and boundary checks. It provides functionality for
 * drawing the map and checking if positions are within valid bounds.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * Initializes the game map with the given width and height.
     * 
     * @param width The width of the game map (default: 20)
     * @param height The height of the game map (default: 20)
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Gets the width of the game map.
     * 
     * @return The width of the map
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return The height of the map
     */
    int getHeight() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * Determines whether a position (x, y) lies within the valid
     * boundaries of the game map.
     * 
     * @param position A pair representing the position to check (x, y)
     * @return True if the position is within bounds, false otherwise
     */
    bool isInBounds(const std::pair<int, int>& position) const;

    /**
     * @brief Draws the game map.
     * 
     * Renders the current state of the game map to the display.
     * This could involve printing characters to console or updating
     * a graphical interface.
     */
    void draw() const;

private:
    /** @brief The width of the game map */
    int width_;
    
    /** @brief The height of the game map */
    int height_;
};

#endif // MAP_H