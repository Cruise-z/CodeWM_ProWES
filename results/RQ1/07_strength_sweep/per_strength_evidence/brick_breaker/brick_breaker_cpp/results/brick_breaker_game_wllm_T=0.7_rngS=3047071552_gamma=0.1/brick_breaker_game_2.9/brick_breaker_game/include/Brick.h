#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's state, including whether it's destroyed
 * and its position within the game environment.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object with default position
     * 
     * Initializes the brick at position (0, 0) and sets it as active
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified position
     * 
     * @param x X-coordinate of the brick
     * @param y Y-coordinate of the brick
     */
    Brick(float x, float y);

    /**
     * @brief Destroy the Brick object
     * 
     * Cleans up any resources managed by the brick.
     */
    ~Brick();

    /**
     * @brief Get the current x-coordinate of the brick
     * 
     * @return float The x-position of the brick
     */
    float getX() const;

    /**
     * @brief Get the current y-coordinate of the brick
     * 
     * @return float The y-position of the brick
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
     * @brief Check if the brick is currently active (not destroyed)
     * 
     * @return true If the brick is active
     * @return false If the brick has been destroyed
     */
    bool isActive() const;

    /**
     * @brief Set the brick's position
     * 
     * @param x New x-coordinate
     * @param y New y-coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     */
    void destroy();

private:
    // Brick properties
    float x_;       /**< Current x-coordinate */
    float y_;       /**< Current y-coordinate */
    float width_;   /**< Width of the brick */
    float height_;  /**< Height of the brick */
    bool is_active_; /**< Whether the brick is currently active */
};

#endif // BRICK_H