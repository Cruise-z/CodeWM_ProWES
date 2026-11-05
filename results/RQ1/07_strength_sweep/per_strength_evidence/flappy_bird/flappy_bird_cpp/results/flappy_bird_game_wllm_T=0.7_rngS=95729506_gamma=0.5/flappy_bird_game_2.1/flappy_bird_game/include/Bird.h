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
     * @brief Construct a new Bird object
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
     * @brief Let the bird fall due to gravity
     * 
     * This method updates the bird's position based on gravitational pull.
     */
    void fall();

    /**
     * @brief Get the bird's current y position
     * 
     * @return float The bird's y coordinate
     */
    float getY() const;

    /**
     * @brief Get the bird's current velocity
     * 
     * @return float The bird's vertical velocity
     */
    float getVelocity() const;

private:
    float y_position;      /**< Current y position of the bird */
    float velocity;        /**< Current vertical velocity of the bird */
    static constexpr float GRAVITY = 0.5f;   /**< Gravity constant */
    static constexpr float FLAP_FORCE = -8.0f; /**< Upward force when flapping */
};

#endif // BIRD_H