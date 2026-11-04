#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's state, including whether it has been destroyed
 * and its position within the game space.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick at the specified position and marks it as not destroyed
     * 
     * @param x The x coordinate of the brick's position
     * @param y The y coordinate of the brick's position
     */
    Brick(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Get the current x position of the brick
     * 
     * @return float The x coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Get the current y position of the brick
     * 
     * @return float The y coordinate of the brick's position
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
     * @brief Check if the brick has been destroyed
     * 
     * @return bool True if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Mark the brick as destroyed
     * 
     * This method sets the brick's destroyed flag to true
     */
    void destroy();

    /**
     * @brief Set the position of the brick
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

private:
    // Brick properties
    float x_;           ///< Current x position
    float y_;           ///< Current y position
    float width_;       ///< Width of the brick
    float height_;      ///< Height of the brick
    bool destroyed_;    ///< Whether the brick has been destroyed
};

#endif // BRICK_H