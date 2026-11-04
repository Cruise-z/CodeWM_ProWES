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
     * @brief Destroy the Bird object
     */
    ~Bird();

    /**
     * @brief Make the bird flap its wings
     * 
     * This method simulates the bird flapping its wings,
     * which causes it to move upward.
     */
    void flap();

    /**
     * @brief Let the bird fall due to gravity
     * 
     * This method updates the bird's position based on gravity.
     */
    void fall();

private:
    float y_position_;      //!< Current Y position of the bird
    float velocity_;        //!< Current vertical velocity of the bird
    static constexpr float kGravity_ = 0.5f;   //!< Gravity constant
    static constexpr float kFlapForce_ = -8.0f; //!< Upward force when flapping
};

#endif // BIRD_H