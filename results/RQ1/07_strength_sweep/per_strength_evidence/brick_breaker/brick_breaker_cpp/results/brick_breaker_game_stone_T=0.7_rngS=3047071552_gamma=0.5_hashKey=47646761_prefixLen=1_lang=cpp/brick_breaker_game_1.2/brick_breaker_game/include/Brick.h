#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the brick's position, size, and destruction state.
 * It provides methods for destroying the brick and accessing its properties.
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
    Brick(float x = 0.0f, float y = 0.0f, float width = 50.0f, float height = 20.0f);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick() = default;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should not be
     * considered part of the game world.
     */
    void destroy();

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true If the brick has been destroyed
     * @return false If the brick is still active
     */
    bool is_destroyed() const;

    /**
     * @brief Get the current x position
     * 
     * @return float The x position
     */
    float get_x() const;

    /**
     * @brief Get the current y position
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

    /**
     * @brief Set the x position
     * 
     * @param x The new x position
     */
    void set_x(float x);

    /**
     * @brief Set the y position
     * 
     * @param y The new y position
     */
    void set_y(float y);

private:
    float x_;           ///< Current x position
    float y_;           ///< Current y position
    float width_;       ///< Width of the brick
    float height_;      ///< Height of the brick
    bool destroyed_;    ///< Destruction state of the brick
};

#endif // BRICK_H