#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the properties and behaviors of a game brick,
 * including its position, size, and destruction state.
 */
class Brick {
private:
    float x_;      ///< X coordinate of the brick's position
    float y_;      ///< Y coordinate of the brick's position
    float width_;  ///< Width of the brick
    float height_; ///< Height of the brick
    bool destroyed_; ///< Destruction state of the brick

public:
    /**
     * @brief Construct a new Brick object with default parameters
     * 
     * Initializes the brick with default position (0, 0), 
     * default dimensions (50.0f, 20.0f), and undestroyed state.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified parameters
     * 
     * @param x Initial X coordinate
     * @param y Initial Y coordinate
     * @param width Brick width
     * @param height Brick height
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
     * @brief Check if the brick is destroyed
     * 
     * @return bool True if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     * 
     * @return bool True if the brick was successfully destroyed, false if already destroyed
     */
    bool destroy();
};

#endif // BRICK_H