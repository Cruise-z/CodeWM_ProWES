#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class handles the brick's position, size, and state (destroyed or not).
 */
class Brick {
private:
    float x_;          ///< X coordinate of the brick's position
    float y_;          ///< Y coordinate of the brick's position
    float width_;      ///< Width of the brick
    float height_;     ///< Height of the brick
    bool destroyed_;   ///< State indicating if the brick is destroyed

public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position, size, and undestroyed state.
     * 
     * @param x Initial X coordinate
     * @param y Initial Y coordinate
     * @param width Width of the brick
     * @param height Height of the brick
     */
    Brick(float x = 0.0f, float y = 0.0f, float width = 50.0f, float height = 20.0f);

    /**
     * @brief Get the current X position of the brick
     * 
     * @return float The X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the brick
     * 
     * @return float The Y coordinate
     */
    float getY() const;

    /**
     * @brief Get the width of the brick
     * 
     * @return float The width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return float The height
     */
    float getHeight() const;

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return bool True if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Sets the brick's destroyed state to true.
     */
    void destroy();

    /**
     * @brief Set the position of the brick
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);
};

#endif // BRICK_H