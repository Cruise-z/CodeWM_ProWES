#ifndef SCORE_H
#define SCORE_H

#include <cstdint>

class Score {
private:
    std::int32_t points_;

public:
    /**
     * Default constructor initializes score to zero
     */
    Score();

    /**
     * Updates the score by adding the specified points
     * @param points The points to add to the current score
     */
    void update(std::int32_t points);

    /**
     * Gets the current score
     * @return The current score
     */
    std::int32_t getPoints() const;
};

#endif // SCORE_H