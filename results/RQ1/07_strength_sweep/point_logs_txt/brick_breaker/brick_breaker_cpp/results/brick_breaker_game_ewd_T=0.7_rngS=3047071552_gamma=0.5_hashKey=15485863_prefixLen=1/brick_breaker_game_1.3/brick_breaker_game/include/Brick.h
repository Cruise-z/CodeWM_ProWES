#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the brick's position, size, and state
 * and provides methods for managing the brick's life cycle.
 */
class Brick {
private:
    int x_;          ///< X coordinate of the brick's top-left corner
    int y_;          ///< Y coordinate of the brick's top-left corner
    int width_;      ///< Width of the brick
    int height_;     ///< Height of the brick
    bool alive_;     ///< Whether the brick is currently alive (visible and destructible)

public:
    /**
     * @brief Construct a new Brick object
     * 
     * @param x Initial x coordinate of the top-left corner
     * @param y Initial y coordinate of the top-left corner
     * @param width Width of the brick (default: 50)
     * @param height Height of the brick (default: 20)
     */
    Brick(int x, int y, int width = 50, int height = 20);

    /**
     * @brief Get the current x coordinate
     * 
     * @return int The x coordinate of the brick's top-left corner
     */
    int getX() const;

    /**
     * @brief Get the current y coordinate
     * 
     * @return int The y coordinate of the brick's top-left corner
     */
    int getY() const;

    /**
     * @brief Get the width of the brick
     * 
     * @return int The width of the brick
     */
    int getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return int The height of the brick
     */
    int getHeight() const;

    /**
     * @brief Check if the brick is alive (not destroyed)
     * 
     * @return bool True if the brick is alive, false otherwise
     */
    bool isAlive() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed, making it no longer visible or destructible.
     */
    void destroy();

    /**
     * @brief Set the position of the brick
     * 
     * @param x New x coordinate of the top-left corner
     * @param y New y coordinate of the top-left corner
     */
    void setPosition(int x, int y);
};

#endif // BRICK_H