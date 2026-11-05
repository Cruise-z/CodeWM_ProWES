#ifndef PIPE_H
#define PIPE_H

/**
 * @brief Pipe class represents a pipe obstacle in the game.
 * 
 * This class manages the pipe's position, movement, and generation logic
 * for the Flappy Bird game.
 */
class Pipe {
public:
    /**
     * @brief Construct a new Pipe object with default parameters
     */
    Pipe();

    /**
     * @brief Move the pipe horizontally towards the left
     * 
     * Updates the pipe's X position based on its movement speed.
     * This method should be called every frame.
     */
    void move();

    /**
     * @brief Generate a new pipe at the right edge of the screen
     * 
     * Resets the pipe's position to the right side of the screen
     * and sets random height for the gap.
     */
    void generate();

    /**
     * @brief Get the current X position of the pipe
     * 
     * @return double The pipe's X coordinate
     */
    double GetX() const;

    /**
     * @brief Get the current Y position of the top pipe
     * 
     * @return double The top pipe's Y coordinate
     */
    double GetTopY() const;

    /**
     * @brief Get the height of the top pipe
     * 
     * @return double The top pipe's height
     */
    double GetTopHeight() const;

    /**
     * @brief Get the Y position of the bottom pipe
     * 
     * @return double The bottom pipe's Y coordinate
     */
    double GetBottomY() const;

    /**
     * @brief Get the height of the bottom pipe
     * 
     * @return double The bottom pipe's height
     */
    double GetBottomHeight() const;

    /**
     * @brief Check if the pipe has moved off the left side of the screen
     * 
     * @return true If the pipe is off-screen to the left
     * @return false If the pipe is still visible on screen
     */
    bool IsOffScreen() const;

    /**
     * @brief Check if the bird has passed the pipe
     * 
     * @param bird_y The bird's Y position
     * @return true If the bird has passed the pipe
     * @return false If the bird hasn't passed the pipe yet
     */
    bool HasPassed(double bird_y) const;

private:
    static constexpr double PIPE_WIDTH = 80.0;          ///< Width of the pipe
    static constexpr double PIPE_GAP = 200.0;           ///< Vertical gap between pipes
    static constexpr double PIPE_SPEED = 3.0;           ///< Horizontal movement speed
    static constexpr double SCREEN_WIDTH = 800.0;       ///< Screen width
    static constexpr double SCREEN_HEIGHT = 600.0;      ///< Screen height
    static constexpr double MIN_PIPE_HEIGHT = 50.0;     ///< Minimum pipe height
    static constexpr double MAX_PIPE_HEIGHT = 500.0;    ///< Maximum pipe height

    double x_position;          ///< Current X coordinate of the pipe
    double top_height;          ///< Height of the top pipe section
    double bottom_y;            ///< Y coordinate of the bottom pipe section
    double bottom_height;       ///< Height of the bottom pipe section
    bool passed;                ///< Flag indicating if bird has passed the pipe
};

#endif // PIPE_H