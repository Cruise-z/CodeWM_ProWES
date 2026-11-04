#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class encapsulates the brick's properties and behavior,
 * including position and destruction state.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object with default position
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified position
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
     * @brief Get the brick's current x position
     * 
     * @return float The x coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Get the brick's current y position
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
     * Marks the brick as destroyed. Once destroyed, the brick
     * should no longer be rendered or participate in collisions.
     */
    void destroy();

private:
    // Brick position
    float x_;
    float y_;
    
    // Brick dimensions
    static constexpr float WIDTH_ = 75.0f;
    static constexpr float HEIGHT_ = 20.0f;
    
    // Brick destruction state
    bool destroyed_;
};

#endif // BRICK_H