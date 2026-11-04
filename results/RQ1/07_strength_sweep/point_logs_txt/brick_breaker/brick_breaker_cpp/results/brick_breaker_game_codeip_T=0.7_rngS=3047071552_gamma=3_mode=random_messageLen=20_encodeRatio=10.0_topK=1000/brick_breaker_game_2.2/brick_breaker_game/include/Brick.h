#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Brick class represents a breakable brick in the game.
 * 
 * This class encapsulates the properties and behavior of a brick,
 * including position, size, and destruction state.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * @param x Initial x coordinate of the brick
     * @param y Initial y coordinate of the brick
     * @param width Width of the brick
     * @param height Height of the brick
     */
    Brick(float x = 0.0f, float y = 0.0f, float width = 0.0f, float height = 0.0f);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick() = default;

    /**
     * @brief Get the current x coordinate of the brick
     * 
     * @return float X coordinate of the brick
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate of the brick
     * 
     * @return float Y coordinate of the brick
     */
    float getY() const;

    /**
     * @brief Get the width of the brick
     * 
     * @return float Width of the brick
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return float Height of the brick
     */
    float getHeight() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(float x, float y);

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
     */
    void destroy();

private:
    float x_;       ///< Current x coordinate
    float y_;       ///< Current y coordinate
    float width_;   ///< Width of the brick
    float height_;  ///< Height of the brick
    bool destroyed_;///< Destruction state of the brick
};

#endif // BRICK_H