#ifndef PIPE_H
#define PIPE_H

/**
 * @brief Pipe class represents a pipe obstacle in the game.
 * 
 * This class manages the pipe's position, size, and movement mechanics
 * including generating new pipes and moving existing ones.
 */
class Pipe {
public:
    /**
     * @brief Construct a new Pipe object with default parameters
     */
    Pipe();

    /**
     * @brief Move the pipe to the left
     * 
     * This method updates the pipe's x position, simulating horizontal movement
     * to create the illusion of the bird flying through pipes.
     */
    void move();

    /**
     * @brief Generate a new pipe at the right edge of the screen
     * 
     * This method resets the pipe's position to the far right, allowing it to
     * be reused for a new pipe generation cycle.
     */
    void generate();

    /**
     * @brief Get the current X position of the pipe
     * 
     * @return float The X coordinate of the pipe's position
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the top pipe
     * 
     * @return float The Y coordinate of the top pipe's position
     */
    float getTopY() const;

    /**
     * @brief Get the height of the top pipe
     * 
     * @return float The height of the top pipe
     */
    float getTopHeight() const;

    /**
     * @brief Get the Y position of the bottom pipe
     * 
     * @return float The Y coordinate of the bottom pipe's position
     */
    float getBottomY() const;

    /**
     * @brief Get the height of the bottom pipe
     * 
     * @return float The height of the bottom pipe
     */
    float getBottomHeight() const;

    /**
     * @brief Check if the pipe has moved off the left side of the screen
     * 
     * @return true If the pipe is no longer visible on the screen
     * @return false If the pipe is still visible on the screen
     */
    bool isOffScreen() const;

private:
    static constexpr float kPipeSpeed = 3.0f;     ///< Speed at which pipes move left
    static constexpr float kPipeWidth = 80.0f;    ///< Width of the pipe
    static constexpr float kGapSize = 200.0f;     ///< Vertical gap between top and bottom pipes
    static constexpr float kPipeXPosition = 800.0f; ///< Initial X position of the pipe

    float x_position_;   ///< Current X coordinate of the pipe
    float top_height_;   ///< Height of the top pipe segment
    float bottom_y_;     ///< Y coordinate of the bottom pipe segment
    float bottom_height_;///< Height of the bottom pipe segment
    bool is_active_;     ///< Flag indicating whether the pipe is currently active
};

#endif // PIPE_H