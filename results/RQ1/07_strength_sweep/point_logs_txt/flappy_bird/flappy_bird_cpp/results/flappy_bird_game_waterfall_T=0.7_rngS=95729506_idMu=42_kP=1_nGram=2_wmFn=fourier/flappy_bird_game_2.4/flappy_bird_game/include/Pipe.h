#ifndef PIPE_H
#define PIPE_H

/**
 * @brief Pipe class represents a pipe obstacle in the Flappy Bird game.
 * 
 * This class encapsulates the properties and behaviors of a pipe,
 * including its position, movement, and generation logic.
 */
class Pipe {
public:
    /**
     * @brief Construct a new Pipe object at default position.
     */
    Pipe();

    /**
     * @brief Move the pipe to the left.
     * 
     * This method updates the pipe's x-position to simulate movement.
     */
    void move();

    /**
     * @brief Generate a new pipe at a random height.
     * 
     * This method resets the pipe's position and sets a new random height
     * for the gap in the pipe.
     */
    void generate();

    /**
     * @brief Get the current X position of the pipe.
     * 
     * @return float The X coordinate of the pipe's position.
     */
    float GetX() const;

    /**
     * @brief Get the current Y position of the top pipe.
     * 
     * @return float The Y coordinate of the top pipe's position.
     */
    float GetTopY() const;

    /**
     * @brief Get the height of the top pipe.
     * 
     * @return float The height of the top pipe.
     */
    float GetTopHeight() const;

    /**
     * @brief Get the Y position of the bottom pipe.
     * 
     * @return float The Y coordinate of the bottom pipe's position.
     */
    float GetBottomY() const;

    /**
     * @brief Get the height of the bottom pipe.
     * 
     * @return float The height of the bottom pipe.
     */
    float GetBottomHeight() const;

    /**
     * @brief Check if the pipe has passed the bird.
     * 
     * @return true If the pipe has passed the bird's x position.
     * @return false If the pipe hasn't passed the bird's x position.
     */
    bool HasPassed() const;

    /**
     * @brief Mark the pipe as passed.
     * 
     * This method marks the pipe as having been passed by the bird,
     * which is used to track when the bird scores points.
     */
    void MarkAsPassed();

private:
    static constexpr float kPipeSpeed = 3.0f;     ///< Speed at which pipes move left
    static constexpr float kPipeWidth = 80.0f;    ///< Width of the pipe
    static constexpr float kGapSize = 200.0f;     ///< Vertical gap between top and bottom pipes
    static constexpr float kPipeX = 600.0f;       ///< Initial X position of the pipe

    float x_position_;    ///< Current X coordinate of the pipe
    float top_height_;    ///< Height of the top pipe
    float bottom_y_;      ///< Y coordinate of the bottom pipe
    bool passed_;         ///< Flag indicating whether the bird has passed this pipe
};

#endif // PIPE_H