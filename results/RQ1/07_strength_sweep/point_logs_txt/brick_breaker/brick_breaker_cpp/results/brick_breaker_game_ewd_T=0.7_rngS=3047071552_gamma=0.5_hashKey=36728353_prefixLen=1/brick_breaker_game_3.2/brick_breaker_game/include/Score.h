#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    Score();
    ~Score();
    
    /**
     * Updates the score by the given amount
     * @param points The points to add to the current score
     */
    void update(int points);
    
    /**
     * Gets the current score
     * @return The current score
     */
    int getScore() const;

private:
    int score_;
};

#endif // SCORE_H