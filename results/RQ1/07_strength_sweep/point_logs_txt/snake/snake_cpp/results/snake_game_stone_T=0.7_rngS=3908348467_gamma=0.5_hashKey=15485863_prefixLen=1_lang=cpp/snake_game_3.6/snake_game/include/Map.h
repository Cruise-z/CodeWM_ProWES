#ifndef MAP_H
#define MAP_H

#include <vector>
#include <utility>

/**
 * Represents the game map.
 * Handles map boundaries and drawing operations.
 */
class Map {
public:
    /**
     * Constructs a new Map instance.
     * @param width The width of the game map
     * @param height The height of the game map
     */
    Map(int width = 20, int height = 20);

    /**
     * Gets the width of the game map.
     * @return The width of the map
     */
    int getWidth() const;

    /**
     * Gets the height of the game map.
     * @return The height of the map
     */
    int getHeight() const;

    /**
     * Checks if a given point is within the bounds of the map.
     * @param point The point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    bool isInBounds(const std::pair<int, int>& point) const;

    /**
     * Draws the game map.
     * This method is responsible for rendering the map to the screen.
     * For headless environments, this can be a no-op.
     */
    void draw() const;

private:
    /**
     * The width of the game map.
     */
    int width_;

    /**
     * The height of the game map.
     */
    int height_;
};

#endif // MAP_H