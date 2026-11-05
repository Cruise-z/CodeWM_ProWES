#ifndef BIRD_H
#define BIRD_H

/**
 * @brief Bird class represents the bird entity in the Flappy Bird game.
 * 
 * This class encapsulates the properties and behaviors of the bird,
 * including its position, velocity, and flapping mechanics.
 */
class Bird {
public:
    /**
     * @brief Construct a new Bird object with default position and velocity.
     */
    Bird();

    /**
     * @brief Make the bird flap its wings.
     * 
     * This method applies an upward impulse to the bird's velocity,
     * simulating the flapping motion.
     */
    void flap();

    /**
     * @brief Apply gravity to make the bird fall.
     * 
     * This method updates the bird's position based on its current velocity
     * and the gravitational pull.
     */
    void fall();

    /**
     * @brief Get the current Y position of the bird.
     * 
     * @return float The Y coordinate of the bird's position.
     */
    float GetY() const;

    /**
     * @brief Get the current Y velocity of the bird.
     * 
     * @return float The vertical velocity of the bird.
     */
    float GetVelocity() const;

private:
    static constexpr float kGravity = 0.5f;     ///< Acceleration due to gravity
    static constexpr float kFlapStrength = -8.0f; ///< Strength of the flap impulse
    static constexpr float kInitialY = 250.0f;  ///< Initial Y position of the bird
    
    float y_position_;    ///< Current Y coordinate of the bird
    float velocity_;      ///< Current vertical velocity of the bird
};

#endif // BIRD_H