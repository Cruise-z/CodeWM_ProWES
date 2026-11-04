#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the brick's position, size, and destruction state.
 * It provides methods for destroying the brick and retrieving its properties.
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
    Brick(float x, float y, float width = 50.0f, float height = 20.0f);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick() = default;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should
     * no longer be rendered or participate in collision detection.
     */
    void destroy();

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick has been destroyed
     * @return false if the brick is still intact
     */
    bool isDestroyed() const;

    /**
     * @brief Get the current x coordinate
     * 
     * @return float The x coordinate of the brick's top-left corner
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate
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

private:
    float x_;          ///< Current x coordinate (top-left corner)
    float y_;          ///< Current y coordinate (top-left corner)
    float width_;      ///< Width of the brick
    float height_;     ///< Height of the brick
    bool destroyed_;   ///< Destruction state of the brick
};

#endif // BRICK_H