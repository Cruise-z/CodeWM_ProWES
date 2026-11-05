#ifndef PIPE_H
#define PIPE_H

/**
 * @brief Pipe entity class
 * 
 * This class represents the pipes in the Flappy Bird game,
 * handling their generation and movement.
 */
class Pipe {
public:
    /**
     * @brief Construct a new Pipe object
     */
    Pipe();

    /**
     * @brief Move the pipe horizontally
     * 
     * This method updates the pipe's position to simulate movement
     * from right to left across the screen.
     */
    void move();

    /**
     * @brief Generate a new pipe at a random height
     * 
     * This method creates a new pipe pair with a random gap position.
     */
    void generate();

    /**
     * @brief Get the pipe's current x position
     * 
     * @return float The pipe's x coordinate
     */
    float getXPosition() const;

    /**
     * @brief Get the pipe's top height
     * 
     * @return float The height of the top pipe
     */
    float getTopHeight() const;

    /**
     * @brief Get the pipe's bottom height
     * 
     * @return float The height of the bottom pipe
     */
    float getBottomHeight() const;

    /**
     * @brief Check if the pipe has moved off the screen
     * 
     * @return true If the pipe is no longer visible
     * @return false If the pipe is still visible
     */
    bool isOffScreen() const;

    /**
     * @brief Check if the bird has passed the pipe
     * 
     * @return true If the bird has passed the pipe
     * @return false If the bird hasn't passed the pipe yet
     */
    bool hasPassed() const;

    /**
     * @brief Mark the pipe as having been passed
     */
    void markAsPassed();

private:
    float x_position_;  //!< Current x position of the pipe
    float top_height_;  //!< Height of the top pipe
    float bottom_height_; //!< Height of the bottom pipe
    bool passed_;       //!< Flag indicating if the bird has passed this pipe
};

#endif // PIPE_H