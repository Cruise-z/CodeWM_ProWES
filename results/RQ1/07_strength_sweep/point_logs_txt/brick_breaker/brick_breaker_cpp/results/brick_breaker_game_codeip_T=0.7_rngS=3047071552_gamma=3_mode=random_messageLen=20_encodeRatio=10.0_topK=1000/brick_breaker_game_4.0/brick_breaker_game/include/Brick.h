#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Brick entity class
 * 
 * This class represents a brick in the game, handling its position
 * and state (destroyed or not).
 */
class Brick {
private:
    float x_;       ///< X coordinate of the brick's position
    float y_;       ///< Y coordinate of the brick's position
    float width_;   ///< Width of the brick
    float height_;  ///< Height of the brick
    bool destroyed_;///< Flag indicating if the brick is destroyed

public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position (0, 0), size (50, 20),
     * and sets it as not destroyed.
     */
    Brick();

    /**
     * @brief Get the current X position of the brick
     * 
     * @return float X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the brick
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
     * @brief Set the position of the brick
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return bool True if brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick
     * should not be rendered or interacted with.
     */
    void destroy();
};

#endif // BRICK_H