#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the brick's position, size, and destruction state.
 * It provides methods for checking if the brick is destroyed and destroying it.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param width Width of the brick
     * @param height Height of the brick
     */
    Brick(float x = 0.0f, float y = 0.0f, float width = 50.0f, float height = 20.0f);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick() = default;

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is not destroyed
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     */
    void destroy();

    /**
     * @brief Get the current x coordinate
     * 
     * @return float X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate
     * 
     * @return float Y coordinate
     */
    float getY() const;

    /**
     * @brief Get the width of the brick
     * 
     * @return float Width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return float Height
     */
    float getHeight() const;

    /**
     * @brief Set the x coordinate
     * 
     * @param x New x coordinate
     */
    void setX(float x);

    /**
     * @brief Set the y coordinate
     * 
     * @param y New y coordinate
     */
    void setY(float y);

private:
    float x_;           ///< Current x coordinate
    float y_;           ///< Current y coordinate
    float width_;       ///< Width of the brick
    float height_;      ///< Height of the brick
    bool destroyed_;    ///< Destruction state of the brick
};

#endif // BRICK_H