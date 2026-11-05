#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game.
 * 
 * This class encapsulates the brick's position, size, and destruction state.
 * It provides methods for checking if the brick is destroyed and destroying it.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object with default properties.
     * 
     * Initializes the brick with default position (0, 0), width (50), and height (20),
     * and sets it as not destroyed.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified properties.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param width Width of the brick
     * @param height Height of the brick
     */
    Brick(float x, float y, float width = 50.0f, float height = 20.0f);

    /**
     * @brief Check if the brick is destroyed.
     * 
     * @return true If the brick has been destroyed
     * @return false If the brick is still intact
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick.
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should not be rendered
     * or participate in collision detection.
     */
    void destroy();

    /**
     * @brief Get the current x coordinate of the brick.
     * 
     * @return float The x coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate of the brick.
     * 
     * @return float The y coordinate
     */
    float getY() const;

    /**
     * @brief Get the width of the brick.
     * 
     * @return float The width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick.
     * 
     * @return float The height
     */
    float getHeight() const;

    /**
     * @brief Set the position of the brick.
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(float x, float y);

private:
    float x_;          ///< Current x coordinate
    float y_;          ///< Current y coordinate
    float width_;      ///< Width of the brick
    float height_;     ///< Height of the brick
    bool destroyed_;   ///< Destruction state of the brick
};

#endif // BRICK_H