#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's state, including whether it's destroyed
 * and its position in the game world.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position and sets it as active.
     * 
     * @param x The x-coordinate of the brick's position
     * @param y The y-coordinate of the brick's position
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
     * @return false if the brick is active
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should not
     * participate in collision detection or rendering.
     */
    void destroy();

    /**
     * @brief Get the brick's x-coordinate position
     * 
     * @return float The x-coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Get the brick's y-coordinate position
     * 
     * @return float The y-coordinate of the brick's position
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

private:
    // Brick position
    float x_;
    float y_;
    
    // Brick dimensions
    static constexpr float width_ = 80.0f;
    static constexpr float height_ = 30.0f;
    
    // Brick state
    bool destroyed_;
};

#endif // BRICK_H