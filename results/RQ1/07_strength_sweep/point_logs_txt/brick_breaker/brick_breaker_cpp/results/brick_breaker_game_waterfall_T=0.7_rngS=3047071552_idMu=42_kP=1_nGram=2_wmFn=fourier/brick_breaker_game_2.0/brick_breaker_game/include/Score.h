#ifndef SCORE_H
#define SCORE_H

/// @brief Score class keeps track of the player's score in the game
class Score {
private:
    int points_;    ///< Current score points

public:
    /// @brief Construct a new Score object with initial score of zero
    Score();

    /// @brief Update the score by adding points
    /// @param points Points to add to the current score
    void update(int points);

    /// @brief Get the current score
    /// @return Current score points
    int getPoints() const;
};

#endif // SCORE_H