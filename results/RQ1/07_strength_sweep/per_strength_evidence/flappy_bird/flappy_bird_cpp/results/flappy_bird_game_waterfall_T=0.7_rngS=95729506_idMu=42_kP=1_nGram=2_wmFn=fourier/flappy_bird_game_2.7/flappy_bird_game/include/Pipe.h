#ifndef PIPE_H
#define PIPE_H

/**
 * @brief Pipe class represents a pipe obstacle in the Flappy Bird game.
 * 
 * This class encapsulates the properties and behaviors of a pipe,
 * including its position, size, and movement mechanics.
 */
class Pipe {
public:
    /**
     * @brief Construct a new Pipe object with default position and size.
     */
    Pipe();

    /**
     * @brief Move the pipe to the left.
     * 
     * This method updates the pipe's x-position to simulate movement
     * across the screen.
     */
    void move();

    /**
     * @brief Generate a new pipe at the right edge of the screen.
     * 
     * This method resets the pipe's position to the far right,
     * with a random height to create a new obstacle.
     */
    void generate();

    /**
     * @brief Get the current X position of the pipe.
     * 
     * @return float The X coordinate of the pipe's position.
     */
    float GetX() const;

    /**
     * @brief Get the current Y position of the pipe.
     * 
     * @return float The Y coordinate of the pipe's position.
     */
    float GetY() const;

    /**
     * @brief Get the width of the pipe.
     * 
     * @return float The width of the pipe.
     */
    float GetWidth() const;

    /**
     * @brief Get the height of the pipe.
     * 
     * @return float The height of the pipe.
     */
    float GetHeight() const;

    /**
     * @brief Check if the pipe has moved off the left side of the screen.
     * 
     * @return true If the pipe is no longer visible on screen.
     * @return false If the pipe is still visible on screen.
     */
    bool IsOffScreen() const;

private:
    static constexpr float kPipeSpeed = 3.0f;     ///< Speed at which pipes move left
    static constexpr float kPipeWidth = 80.0f;    ///< Width of the pipe
    static constexpr float kGapSize = 200.0f;     ///< Vertical gap between top and bottom pipes
    
    float x_position_;    ///< Current X coordinate of the pipe
    float y_position_;    ///< Current Y coordinate of the pipe
    float width_;         ///< Width of the pipe
    float height_;        ///< Height of the pipe
    bool is_off_screen_;  ///< Flag indicating if the pipe is off-screen
};

#endif // PIPE_H