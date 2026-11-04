#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class handles the brick's position, size, and destruction state.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * @param x Initial x position
     * @param y Initial y position
     * @param width Width of the brick
     * @param height Height of the brick
     */
    Brick(float x, float y, float width, float height);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick() = default;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should not be rendered
     * or participate in collision detection.
     */
    void destroy();

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true If the brick has been destroyed
     * @return false If the brick is still intact
     */
    bool is_destroyed() const;

    /**
     * @brief Get the current x position of the brick
     * 
     * @return float The x position
     */
    float get_x() const;

    /**
     * @brief Get the current y position of the brick
     * 
     * @return float The y position
     */
    float get_y() const;

    /**
     * @brief Get the width of the brick
     * 
     * @return float The width
     */
    float get_width() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return float The height
     */
    float get_height() const;

private:
    float x_;       ///< Current x position
    float y_;       ///< Current y position
    float width_;   ///< Width of the brick
    float height_;  ///< Height of the brick
    bool destroyed_;///< Destruction state of the brick
};

#endif // BRICK_H