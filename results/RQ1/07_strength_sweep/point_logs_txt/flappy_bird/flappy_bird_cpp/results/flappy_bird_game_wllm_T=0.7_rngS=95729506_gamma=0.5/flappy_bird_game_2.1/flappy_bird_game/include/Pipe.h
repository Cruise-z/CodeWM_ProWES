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
     * This method creates a new pipe with a random gap position.
     */
    void generate();

    /**
     * @brief Get the pipe's current x position
     * 
     * @return float The pipe's x coordinate
     */
    float getX() const;

    /**
     * @brief Get the pipe's gap position
     * 
     * @return float The y coordinate of the gap in the pipe
     */
    float getGapPosition() const;

    /**
     * @brief Check if the pipe has moved off-screen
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
     * 
     * This method sets the flag indicating that the bird has passed this pipe.
     */
    void markAsPassed();

private:
    float x_position;      /**< Current x position of the pipe */
    float gap_position;    /**< Y coordinate of the gap in the pipe */
    static constexpr float SPEED = 3.0f;     /**< Speed at which pipes move */
    static constexpr float PIPE_WIDTH = 80.0f; /**< Width of the pipe */
    static constexpr float GAP_SIZE = 200.0f;  /**< Height of the gap */
    static constexpr float SCREEN_WIDTH = 800.0f; /**< Width of the game screen */
    bool passed;           /**< Flag indicating if the bird has passed the pipe */
};

#endif // PIPE_H