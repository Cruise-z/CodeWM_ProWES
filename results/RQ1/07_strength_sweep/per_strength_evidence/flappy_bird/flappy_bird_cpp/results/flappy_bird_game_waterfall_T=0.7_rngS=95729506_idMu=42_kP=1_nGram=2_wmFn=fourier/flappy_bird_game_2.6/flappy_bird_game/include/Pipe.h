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
     * This method creates a new pipe with a randomized vertical position
     * while maintaining appropriate spacing from other pipes.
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
     * @brief Get the current Y position of the bottom pipe.
     * 
     * @return float The Y coordinate of the bottom pipe's position.
     */
    float GetBottomY() const;

    /**
     * @brief Check if the pipe has moved off-screen.
     * 
     * @return true If the pipe is no longer visible on screen
     * @return false If the pipe is still visible on screen
     */
    bool IsOffScreen() const;

    /**
     * @brief Check if the bird has passed the pipe.
     * 
     * @param bird_x The X position of the bird
     * @return true If the bird has passed the pipe
     * @return false If the bird hasn't passed the pipe yet
     */
    bool HasPassed(float bird_x) const;

private:
    static constexpr float kPipeSpeed = 3.0f;     ///< Speed at which pipes move left
    static constexpr float kPipeWidth = 80.0f;    ///< Width of the pipe
    static constexpr float kPipeGap = 200.0f;     ///< Vertical gap between top and bottom pipes
    static constexpr float kPipeSpawnX = 800.0f;  ///< X position where new pipes spawn
    
    float x_position_;    ///< Current X coordinate of the pipe
    float top_height_;    ///< Height of the top pipe
    float bottom_y_;      ///< Y coordinate of the bottom pipe's top edge
    bool passed_;         ///< Flag indicating whether bird has passed this pipe
};

#endif // PIPE_H