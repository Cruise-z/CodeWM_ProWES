#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score and tracks destroyed tanks.
 * 
 * The Score class encapsulates the scoring system, allowing updates
 * when tanks are destroyed and providing access to the current score.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with zero initial score.
     */
    Score();

    /**
     * @brief Updates the score based on the number of tanks destroyed.
     * 
     * @param tanks_destroyed The number of tanks destroyed in the event
     */
    void update(int tanks_destroyed);

    /**
     * @brief Gets the current score.
     * 
     * @return The current score value
     */
    int get_score() const;

private:
    int score_;  ///< The current score value
};

#endif // SCORE_H