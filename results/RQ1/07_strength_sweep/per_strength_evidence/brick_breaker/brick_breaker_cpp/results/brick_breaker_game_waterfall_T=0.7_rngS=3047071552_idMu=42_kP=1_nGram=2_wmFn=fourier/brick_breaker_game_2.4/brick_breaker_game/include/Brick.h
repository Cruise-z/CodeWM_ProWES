#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Brick entity class
 * 
 * Represents a brick in the game that can be destroyed by the ball.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * @param x X coordinate of the brick's position
     * @param y Y coordinate of the brick's position
     */
    Brick(float x, float y);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is intact
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     * 
     * @return void
     */
    void destroy();

    /**
     * @brief Set the brick's position
     * 
     * @param x X coordinate of the brick's position
     * @param y Y coordinate of the brick's position
     * @return void
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the brick's x position
     * 
     * @return float X coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Get the brick's y position
     * 
     * @return float Y coordinate of the brick's position
     */
    float getY() const;

    /**
     * @brief Get the brick's width
     * 
     * @return float Width of the brick
     */
    float getWidth() const;

    /**
     * @brief Get the brick's height
     * 
     * @return float Height of the brick
     */
    float getHeight() const;

private:
    // Brick position
    float x_;
    float y_;
    
    // Brick dimensions
    static constexpr float width_ = 80.0f;
    static constexpr float height_ = 30.0f;
    
    // Brick destruction state
    bool destroyed_;
};

#endif // BRICK_H