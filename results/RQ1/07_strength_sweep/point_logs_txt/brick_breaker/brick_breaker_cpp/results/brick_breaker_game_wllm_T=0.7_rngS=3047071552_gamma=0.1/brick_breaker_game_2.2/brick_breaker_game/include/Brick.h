#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class encapsulates the brick's position, size, and state.
 * Bricks can be destroyed when hit by the ball.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position, size, and state.
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Set the brick's position
     * 
     * @param x The x-coordinate of the brick's position
     * @param y The y-coordinate of the brick's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the brick's current x-position
     * 
     * @return float The x-coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Get the brick's current y-position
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

    /**
     * @brief Set the brick's width
     * 
     * @param width The new width of the brick
     */
    void setWidth(float width);

    /**
     * @brief Set the brick's height
     * 
     * @param height The new height of the brick
     */
    void setHeight(float height);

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
     * Marks the brick as destroyed. Once destroyed, the brick should not be rendered
     * or interacted with in the game.
     */
    void destroy();

private:
    // Brick properties
    float x_;           ///< Current x-coordinate position
    float y_;           ///< Current y-coordinate position
    float width_;       ///< Width of the brick
    float height_;      ///< Height of the brick
    bool destroyed_;    ///< State indicating if the brick is destroyed
};

#endif // BRICK_H