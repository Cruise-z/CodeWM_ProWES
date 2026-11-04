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
     * @return true if the bird has passed the pipe
     * @return false otherwise
     */
    bool hasPassed() const;

    /**
     * @brief Reset the pipe state
     * 
     * Resets the pipe to its initial state
     */
    void reset();

private:
    static constexpr float kPipeSpeed = 3.0f;        ///< Speed at which pipes move left
    static constexpr float kPipeGap = 150.0f;        ///< Vertical gap between top and bottom pipes
    static constexpr float kPipeWidth = 80.0f;       ///< Width of each pipe
    static constexpr float kPipeX = 600.0f;          ///< Initial X position of pipes
    
    float top_pipe_y_;    ///< Y position of the top pipe
    float bottom_pipe_y_; ///< Y position of the bottom pipe
    float pipe_x_;        ///< X position of the pipes
    bool passed_;         ///< Flag indicating if bird has passed the pipe
};

#endif // PIPE_H