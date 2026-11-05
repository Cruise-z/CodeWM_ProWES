#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a breakable brick in the game
 * 
 * The Brick class manages the brick's position, size, and state
 * within the game space. It encapsulates the brick's physical properties
 * and provides methods for checking if the brick has been destroyed.
 */
class Brick {
private:
    float x_;         ///< X coordinate of the brick's position
    float y_;         ///< Y coordinate of the brick's position
    float width_;     ///< Width of the brick
    float height_;    ///< Height of the brick
    bool destroyed_;  ///< Flag indicating if the brick has been destroyed

public:
    /**
     * @brief Construct a new Brick object with default parameters
     * 
     * Initializes the brick with default position at (0, 0),
     * size 50x20 units, and sets it as not destroyed.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified parameters
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Width of the brick
     * @param height Height of the brick
     */
    Brick(float x, float y, float width, float height);

    /**
     * @brief Get the current X position of the brick
     * 
     * @return float X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the brick
     * 
     * @return float Y coordinate
     */
    float getY() const;

    /**
     * @brief Get the width of the brick
     * 
     * @return float Brick width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return float Brick height
     */
    float getHeight() const;

    /**
     * @brief Check if the brick has been destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is intact
     */
    bool isDestroyed() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be
     * revived or restored.
     */
    void destroy();
};

#endif // BRICK_H