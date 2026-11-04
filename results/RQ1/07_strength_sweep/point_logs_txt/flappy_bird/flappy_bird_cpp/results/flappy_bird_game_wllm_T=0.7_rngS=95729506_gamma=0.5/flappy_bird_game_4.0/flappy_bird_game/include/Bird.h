#ifndef BIRD_H
#define BIRD_H

/**
 * @brief Bird entity class
 * 
 * This class represents the bird in the Flappy Bird game,
 * handling its movement and physics.
 */
class Bird {
public:
    /**
     * @brief Constructor for Bird
     * 
     * Initializes the bird with default properties.
     */
    Bird();

    /**
     * @brief Make the bird flap
     * 
     * This method simulates the bird flapping its wings,
     * which causes it to move upward.
     */
    void flap();

    /**
     * @brief Apply gravity to make the bird fall
     * 
     * This method updates the bird's position based on gravity
     * to simulate falling motion.
     */
    void fall();

    /**
     * @brief Get the bird's current Y position
     * 
     * @return float The current Y coordinate of the bird
     */
    float getY() const;

    /**
     * @brief Get the bird's current velocity
     * 
     * @return float The current vertical velocity of the bird
     */
    float getVelocity() const;

private:
    float y_;          ///< Current Y position of the bird
    float velocity_;   ///< Current vertical velocity of the bird
    static constexpr float kGravity_ = 0.5f;    ///< Gravity constant
    static constexpr float kFlapForce_ = -8.0f; ///< Upward force when flapping
};

#endif // BIRD_H