#ifndef MAP_H
#define MAP_H

/**
 * @brief Game map class
 * 
 * This class represents the game map, defining its boundaries
 * and providing methods for drawing the map.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object
     * @param width Width of the map
     * @param height Height of the map
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Get the width of the map
     * @return Width of the map
     */
    int getWidth() const;

    /**
     * @brief Get the height of the map
     * @return Height of the map
     */
    int getHeight() const;

    /**
     * @brief Draw the game map
     * 
     * This method outputs the current state of the map to the console.
     * It shows the boundaries and positions of the snake and food.
     */
    void draw() const;

    /**
     * @brief Check if a position is within the map boundaries
     * @param pos Position to check
     * @return True if position is within map boundaries, false otherwise
     */
    bool isInBounds(const Position& pos) const;

private:
    int width_;   ///< Width of the game map
    int height_;  ///< Height of the game map
};

#endif // MAP_H