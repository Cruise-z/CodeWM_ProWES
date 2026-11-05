#ifndef BRICK_H
#define BRICK_H

#include <utility>

/**
 * @brief Represents a brick in the game
 * 
 * This class handles the brick's position and state logic.
 */
class Brick {
private:
    std::pair<int, int> position;  ///< Current position of the brick (x, y)
    int width;                     ///< Width of the brick
    int height;                    ///< Height of the brick
    bool destroyed;                ///< Whether the brick has been destroyed

public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick at the specified position with default dimensions.
     * 
     * @param x The x coordinate of the brick's top-left corner
     * @param y The y coordinate of the brick's top-left corner
     */
    Brick(int x = 0, int y = 0);

    /**
     * @brief Get the current position of the brick
     * 
     * @return std::pair<int, int> The (x, y) position of the brick
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x The x coordinate
     * @param y The y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Check if the brick has been destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is still intact
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     */
    void destroy();
};

#endif // BRICK_H