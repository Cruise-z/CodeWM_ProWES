#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's position, size, and state (destroyed or not)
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
     * @brief Set the brick's position
     * 
     * @param x The x-coordinate of the brick's position
     * @param y The y-coordinate of the brick's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the brick's x-coordinate position
     * 
     * @return float The x-coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Get the brick's y-coordinate position
     * 
     * @return float The y-coordinate of the brick's position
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
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is intact
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed
     * 
     * @return void
     */
    void destroy();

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