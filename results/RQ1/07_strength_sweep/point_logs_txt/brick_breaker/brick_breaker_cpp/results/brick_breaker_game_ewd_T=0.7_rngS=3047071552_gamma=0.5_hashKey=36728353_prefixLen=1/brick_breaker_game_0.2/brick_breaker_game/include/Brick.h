#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's state, including whether it's destroyed
 * and its position on the screen
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position and state
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick has been destroyed
     * @return false if the brick is still intact
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed, making it no longer active in the game
     */
    void destroy();

    /**
     * @brief Get the brick's current x position
     * 
     * @return float The x coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Get the brick's current y position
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
     * @brief Set the brick's position
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

private:
    // Brick position
    float x_;
    float y_;
    
    // Brick dimensions
    float width_;
    float height_;
    
    // Brick state
    bool destroyed_;
};

#endif // BRICK_H