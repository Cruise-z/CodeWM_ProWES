#ifndef SCORE_H
#define SCORE_H

#include <string>
#include <cstdint>

/**
 * @brief Score class handles the scoring logic in the game.
 *        It keeps track of the player's score and provides methods to update it.
 */
class Score {
private:
    std::uint32_t points_;  ///< Current score points

public:
    /**
     * @brief Construct a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score() = default;

    /**
     * @brief Update the score by adding points
     * @param points Points to add to the current score
     */
    void update(std::uint32_t points);

    /**
     * @brief Get the current score
     * @return std::uint32_t Current score points
     */
    std::uint32_t getPoints() const;
};

#endif // SCORE_H