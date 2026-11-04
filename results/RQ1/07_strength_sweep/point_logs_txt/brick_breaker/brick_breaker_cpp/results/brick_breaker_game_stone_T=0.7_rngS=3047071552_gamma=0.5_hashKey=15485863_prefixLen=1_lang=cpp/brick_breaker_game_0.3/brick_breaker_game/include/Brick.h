#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the brick's position, size, and state (destroyed or not).
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position (0, 0) and size (50, 20).
     * The brick is initially not destroyed.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified parameters
     * 
     * @param x The x coordinate of the brick's position
     * @param y The y coordinate of the brick's position
     * @param width The width of the brick
     * @param height The height of the brick
     */
    Brick(float x, float y, float width, float height);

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
     * @brief Set the brick's position
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the brick's dimensions
     * 
     * @param width The new width of the brick
     * @param height The new height of the brick
     */
    void setSize(float width, float height);

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true If the brick has been destroyed
     * @return false If the brick is still intact
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should not be rendered
     * or interacted with in the game.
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