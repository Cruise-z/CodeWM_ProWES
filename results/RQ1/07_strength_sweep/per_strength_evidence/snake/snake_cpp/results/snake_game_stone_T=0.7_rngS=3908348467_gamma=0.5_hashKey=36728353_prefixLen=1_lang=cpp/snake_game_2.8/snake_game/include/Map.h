#ifndef MAP_H
#define MAP_H

/**
 * @brief Represents the game map boundaries.
 * 
 * The Map class defines the dimensions of the game area and provides
 * methods for checking if positions are within the map boundaries.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object.
     * 
     * @param width Width of the map in grid units
     * @param height Height of the map in grid units
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Get the width of the map.
     * 
     * @return int representing the map width
     */
    int getWidth() const;

    /**
     * @brief Get the height of the map.
     * 
     * @return int representing the map height
     */
    int getHeight() const;

    /**
     * @brief Check if a given position is within the map boundaries.
     * 
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return true if position is within boundaries, false otherwise
     */
    bool isInBounds(int x, int y) const;

    /**
     * @brief Check if a given point is within the map boundaries.
     * 
     * @param point Point to check
     * @return true if point is within boundaries, false otherwise
     */
    bool isInBounds(const Point& point) const;

private:
    int width_;   ///< Width of the map in grid units
    int height_;  ///< Height of the map in grid units
};

#endif // MAP_H