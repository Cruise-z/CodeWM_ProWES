#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the properties and behavior of a brick,
 * including its position, size, and destruction state.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object with default position and size
     * 
     * @param x The x coordinate of the brick's position
     * @param y The y coordinate of the brick's position
     */
    Brick(float x, float y);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Set the brick's position
     * 
     * @param x The x coordinate of the brick's position
     * @param y The y coordinate of the brick's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the brick's x position
     * 
     * @return float The x coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Get the brick's y position
     * 
     * @return float The y coordinate of the brick's position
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
     * @return true if the brick is destroyed
     * @return false if the brick is active
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should not be rendered or collide.
     */
    void destroy();

private:
    // Brick position
    float x_;
    float y_;
    
    // Brick dimensions
    static constexpr float WIDTH_ = 80.0f;
    static constexpr float HEIGHT_ = 30.0f;
    
    // Brick destruction state
    bool destroyed_;
};

#endif // BRICK_H