#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the properties and behavior of a game brick,
 * including its position, state (alive/dead), and related functionalities.
 */
class Brick {
private:
    int x_;          ///< X coordinate of the brick's position
    int y_;          ///< Y coordinate of the brick's position
    bool alive_;     ///< Whether the brick is currently alive (visible and functional)

public:
    /**
     * @brief Construct a new Brick object with default position and alive state
     */
    Brick();

    /**
     * @brief Get the current X position of the brick
     * 
     * @return int X coordinate
     */
    int getX() const;

    /**
     * @brief Get the current Y position of the brick
     * 
     * @return int Y coordinate
     */
    int getY() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Check if the brick is currently alive
     * 
     * @return true if the brick is alive
     * @return false if the brick is destroyed
     */
    bool isAlive() const;

    /**
     * @brief Destroy the brick
     * 
     * This function marks the brick as destroyed, making it no longer active
     * in the game.
     */
    void destroy();
};

#endif // BRICK_H