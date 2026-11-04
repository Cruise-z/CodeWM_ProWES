#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * The Brick class handles the brick's state (alive/dead) and position
 * within the game environment.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position and alive state
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Get the brick's x position
     * 
     * @return float The x coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Get the brick's y position
     * 
     * @return float The y coordinate of the brick's position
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
     * @brief Check if the brick is alive
     * 
     * @return true if the brick is alive
     * @return false if the brick is destroyed
     */
    bool isAlive() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed, making it no longer active in the game
     */
    void destroy();

    /**
     * @brief Set the brick's position
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

private:
    // Brick properties
    float x_;        ///< Current x position
    float y_;        ///< Current y position
    float width_;    ///< Width of the brick
    float height_;   ///< Height of the brick
    bool alive_;     ///< Whether the brick is currently alive
};

#endif // BRICK_H