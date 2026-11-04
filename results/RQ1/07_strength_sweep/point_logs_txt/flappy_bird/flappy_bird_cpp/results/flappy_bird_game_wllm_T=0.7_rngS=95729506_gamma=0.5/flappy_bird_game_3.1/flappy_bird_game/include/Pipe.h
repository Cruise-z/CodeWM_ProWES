#ifndef PIPE_H
#define PIPE_H

/**
 * @brief Pipe entity class
 * 
 * This class represents a pipe obstacle in the Flappy Bird game,
 * handling its generation and movement.
 */
class Pipe {
public:
    /**
     * @brief Construct a new Pipe object
     */
    Pipe();

    /**
     * @brief Destroy the Pipe object
     */
    ~Pipe();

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
     * This method creates a new pipe with a random vertical position
     * to create varying obstacles for the player.
     */
    void generate();

private:
    float x_position_;      //!< Current X position of the pipe
    float top_height_;      //!< Height of the top portion of the pipe
    float bottom_y_;        //!< Y position of the bottom portion of the pipe
    float bottom_height_;   //!< Height of the bottom portion of the pipe
    static constexpr float kSpeed_ = 3.0f;    //!< Horizontal speed of the pipe
    static constexpr float kGap_ = 150.0f;    //!< Vertical gap between top and bottom pipes
    static constexpr float kWidth_ = 80.0f;   //!< Width of the pipe
};

#endif // PIPE_H