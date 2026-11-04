#ifndef BRICK_H
#define BRICK_H

#include <utility>

/**
 * @brief Represents a brick in the game
 * 
 * This class handles the brick's position and state management.
 */
class Brick {
private:
    std::pair<int, int> position;  ///< Current position of the brick (x, y)
    bool destroyed;                ///< Flag indicating if the brick is destroyed

public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick at the specified position and sets it as not destroyed.
     * 
     * @param x The x coordinate of the brick's position
     * @param y The y coordinate of the brick's position
     */
    Brick(int x, int y);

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
     * @brief Check if the brick is destroyed
     * 
     * @return true If the brick has been destroyed
     * @return false If the brick is still intact
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed.
     */
    void destroy();
};

#endif // BRICK_H