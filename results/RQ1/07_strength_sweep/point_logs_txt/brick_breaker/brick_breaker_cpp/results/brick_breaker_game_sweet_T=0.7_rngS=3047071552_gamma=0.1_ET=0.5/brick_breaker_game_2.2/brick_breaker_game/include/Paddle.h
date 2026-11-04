#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class manages the paddle's position and movement behavior
 * within the game environment.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object with default position
     * 
     * Initializes the paddle at position (0, 0)
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle vertically
     * 
     * Updates the paddle's position based on the given delta
     * 
     * @param deltaY Change in y-position
     */
    void move(int deltaY);

    /**
     * @brief Set the paddle's position
     * 
     * @param x New x-coordinate position
     * @param y New y-coordinate position
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the paddle's current x-position
     * 
     * @return int Current x-coordinate
     */
    int getX() const;

    /**
     * @brief Get the paddle's current y-position
     * 
     * @return int Current y-coordinate
     */
    int getY() const;

    /**
     * @brief Get the paddle's width
     * 
     * @return int Width of the paddle
     */
    int getWidth() const;

    /**
     * @brief Get the paddle's height
     * 
     * @return int Height of the paddle
     */
    int getHeight() const;

private:
    // Paddle position
    int x_;
    int y_;
    
    // Paddle dimensions
    static const int kWidth = 10;
    static const int kHeight = 50;
};

#endif // PADDLE_H