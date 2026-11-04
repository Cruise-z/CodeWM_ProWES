#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class encapsulates the brick's properties and behavior,
 * including position, size, and destruction state.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object with default position and size
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Get the current X position of the brick
     * 
     * @return float The X coordinate of the brick's center
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the brick
     * 
     * @return float The Y coordinate of the brick's center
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
     * @brief Set the position of the brick
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is active
     */
    bool isDestroyed() const;

    /**
     * @brief Mark the brick as destroyed
     * 
     * This method sets the brick's destroyed flag to true,
     * indicating that it should no longer be rendered or interacted with.
     */
    void destroy();

private:
    // Brick properties
    float x_;           ///< Current X position
    float y_;           ///< Current Y position
    float width_;       ///< Brick width
    float height_;      ///< Brick height
    bool destroyed_;    ///< Destruction state flag
};

#endif // BRICK_H