#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class handles the brick's position, size, and state (destroyed or not).
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick at the specified position with default size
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
     * @brief Get the width of the brick
     * 
     * @return float The width of the brick
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return float The height of the brick
     */
    float getHeight() const;

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is still active
     */
    bool isDestroyed() const;

    /**
     * @brief Mark the brick as destroyed
     * 
     * This method sets the brick's destroyed state to true
     */
    void destroy();

    /**
     * @brief Set the brick's position
     * 
     * @param x The new x coordinate of the top-left corner
     * @param y The new y coordinate of the top-left corner
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the brick's dimensions
     * 
     * @param width The new width
     * @param height The new height
     */
    void setSize(float width, float height);

private:
    // Brick properties
    float x_;           ///< X coordinate of the brick's top-left corner
    float y_;           ///< Y coordinate of the brick's top-left corner
    float width_;       ///< Width of the brick
    float height_;      ///< Height of the brick
    bool destroyed_;    ///< Whether the brick has been destroyed
    static constexpr float kDefaultWidth_ = 60.0f;   ///< Default brick width
    static constexpr float kDefaultHeight_ = 20.0f;  ///< Default brick height
};

#endif // BRICK_H