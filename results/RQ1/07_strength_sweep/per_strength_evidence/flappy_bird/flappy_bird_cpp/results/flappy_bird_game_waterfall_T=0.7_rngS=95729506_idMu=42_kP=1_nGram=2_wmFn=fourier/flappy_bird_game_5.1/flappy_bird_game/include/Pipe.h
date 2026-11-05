#ifndef PIPE_H
#define PIPE_H

/**
 * @brief Pipe class represents the pipes in the Flappy Bird game
 * 
 * This class manages the generation, positioning, and movement of pipes
 * in the game. Pipes come in pairs (top and bottom) and move from right to left.
 */
class Pipe {
public:
    /**
     * @brief Construct a new Pipe object
     * 
     * Initializes the pipe with default properties and sets up the pipe pair
     */
    Pipe();

    /**
     * @brief Move the pipes to the left
     * 
     * Updates the position of the pipes based on the game's scroll speed
     */
    void move();

    /**
     * @brief Generate a new pair of pipes
     * 
     * Creates a new pair of top and bottom pipes at a random height
     * 
     * @return true if pipe pair was successfully generated
     * @return false if generation failed
     */
    bool generate();

    /**
     * @brief Check if the pipe has passed the bird
     * 
     * Determines whether the bird has passed through the pipe pair
     * 
     * @return true if the pipe has been passed
     * @return false if the pipe hasn't been passed yet
     */
    bool hasPassed() const;

    /**
     * @brief Reset the pipe state
     * 
     * Resets the pipe to its initial state
     */
    void reset();

    /**
     * @brief Get the x position of the pipe
     * 
     * @return float The horizontal position of the pipe
     */
    float getX() const;

    /**
     * @brief Get the gap position of the pipe
     * 
     * @return float The vertical position of the gap between top and bottom pipes
     */
    float getGapPosition() const;

    /**
     * @brief Check if the pipe is visible on screen
     * 
     * @return true if the pipe is visible
     * @return false if the pipe is off-screen
     */
    bool isVisible() const;

private:
    static constexpr float kPipeSpeed = 3.0f;     ///< Speed at which pipes move left
    static constexpr float kPipeWidth = 80.0f;    ///< Width of each pipe
    static constexpr float kPipeGap = 200.0f;     ///< Vertical gap between top and bottom pipes
    static constexpr float kPipeExitX = -kPipeWidth; ///< X position where pipe exits screen
    
    float x_position_;   ///< Current horizontal position
    float gap_position_; ///< Vertical position of the gap between pipes
    bool passed_;        ///< Flag indicating if bird has passed this pipe
    bool visible_;       ///< Flag indicating if pipe is currently visible
};

#endif // PIPE_H