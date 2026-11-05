#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class handles the brick's position, state, and destruction logic.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick at the specified position with default dimensions
     * 
     * @param x The x coordinate of the brick's top-left corner
     * @param y The y coordinate of the brick's top-left corner
     */
    Brick(float x, float y);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Get the current x position of the brick
     * 
     * @return float The x coordinate of the brick's top-left corner
     */
    float getX() const;

    /**
     * @brief Get the current y position of the brick
     * 
     * @return float The y coordinate of the brick's top-left corner
     */
    float getY() const;

    /**
     * @brief Get the brick's width
     * 
     * @return float The width of the brick
     */
    float getWidth() const;

    /**
     * @brief Get the brick's height
     * 
     * @return float The height of the brick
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
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     */
    void destroy();

    /**
     * @brief Set the brick's position
     * 
     * @param x The new x coordinate of the brick's top-left corner
     * @param y The new y coordinate of the brick's top-left corner
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the brick's dimensions
     * 
     * @param width The new width of the brick
     * @param height The new height of the brick
     */
    void setDimensions(float width, float height);

private:
    // Brick properties
    float x_;           ///< X coordinate of the brick's top-left corner
    float y_;           ///< Y coordinate of the brick's top-left corner
    float width_;       ///< Width of the brick
    float height_;      ///< Height of the brick
    bool destroyed_;    ///< Flag indicating whether the brick is destroyed
    static constexpr float kDefaultWidth_ = 60.0f;   ///< Default brick width
    static constexpr float kDefaultHeight_ = 20.0f;  ///< Default brick height
};

#endif // BRICK_H