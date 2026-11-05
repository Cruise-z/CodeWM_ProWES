#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the properties and behavior of a game brick,
 * including its position, size, and destruction state.
 */
class Brick {
private:
    float x_;       ///< X coordinate of the brick's position
    float y_;       ///< Y coordinate of the brick's position
    float width_;   ///< Width of the brick
    float height_;  ///< Height of the brick
    bool destroyed_;///< Destruction state of the brick

public:
    /**
     * @brief Construct a new Brick object with default parameters
     * 
     * Creates a brick with default position at (0, 0), dimensions of 80x20,
     * and an undestroyed state.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with custom parameters
     * 
     * @param x Initial x position
     * @param y Initial y position
     * @param width Brick width
     * @param height Brick height
     */
    Brick(float x, float y, float width, float height);

    /**
     * @brief Get the current x position of the brick
     * 
     * @return float The x coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y position of the brick
     * 
     * @return float The y coordinate
     */
    float getY() const;

    /**
     * @brief Get the width of the brick
     * 
     * @return float The brick width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return float The brick height
     */
    float getHeight() const;

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true If the brick is destroyed
     * @return false If the brick is not destroyed
     */
    bool isDestroyed() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x New x position
     * @param y New y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     */
    void destroy();
};

#endif // BRICK_H