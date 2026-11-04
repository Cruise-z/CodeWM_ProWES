#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    /**
     * Constructor for Score class
     * @param initial_points Initial score value (default: 0)
     */
    explicit Score(int initial_points = 0);
    
    /**
     * Updates the score when a brick is destroyed
     * @param points Points to add to the current score
     */
    void update(int points);
    
    /**
     * Gets the current score
     * @return Current score value
     */
    int get_score() const;
    
    /**
     * Resets the score to zero
     */
    void reset();
};

#endif // SCORE_H