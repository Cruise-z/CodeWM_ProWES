#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game's scoring system.
 * 
 * The Score class encapsulates the scoring logic, allowing for score updates
 * and retrieval. It provides a simple interface for tracking points earned
 * during gameplay.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with initial score of zero.
     * 
     * Initializes the scoring system with a default score of 0.
     */
    Score();

    /**
     * @brief Destroys the Score instance.
     */
    ~Score();

    /**
     * @brief Updates the current score by adding the specified points.
     * 
     * @param points The number of points to add to the current score.
     */
    void update(int points);

    /**
     * @brief Gets the current score.
     * 
     * @return The current score value.
     */
    int get_score() const;

private:
    int score_;  ///< The current score value
};

#endif // SCORE_H