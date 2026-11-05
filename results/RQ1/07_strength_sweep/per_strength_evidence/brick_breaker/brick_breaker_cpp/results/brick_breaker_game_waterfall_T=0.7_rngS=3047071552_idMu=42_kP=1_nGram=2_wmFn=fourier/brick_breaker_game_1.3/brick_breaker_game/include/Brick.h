#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's position, state, and destruction logic
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object with default position
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Set the brick's position
     * 
     * @param x X coordinate of the brick's position
     * @param y Y coordinate of the brick's position
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the brick's current X position
     * 
     * @return int Current X position
     */
    int getX() const;

    /**
     * @brief Get the brick's current Y position
     * 
     * @return int Current Y position
     */
    int getY() const;

    /**
     * @brief Get the brick's width
     * 
     * @return int Width of the brick
     */
    int getWidth() const;

    /**
     * @brief Get the brick's height
     * 
     * @return int Height of the brick
     */
    int getHeight() const;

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
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     */
    void destroy();

private:
    // Brick position
    int x_;
    int y_;
    
    // Brick dimensions
    static constexpr int WIDTH_ = 75;
    static constexpr int HEIGHT_ = 20;
    
    // Brick state
    bool destroyed_;
};

#endif // BRICK_H