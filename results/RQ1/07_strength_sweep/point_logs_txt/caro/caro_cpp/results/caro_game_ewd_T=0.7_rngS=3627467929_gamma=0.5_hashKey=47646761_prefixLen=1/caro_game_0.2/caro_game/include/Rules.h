#ifndef RULES_H
#define RULES_H

/**
 * Rules class handles the game rules logic
 * This includes checking for wins, draws, and other game state conditions
 */
class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    /**
     * Check if there is a winner in the current game state
     * @return true if there is a winner, false otherwise
     */
    bool check_win() const;
    
    /**
     * Check if the game is a draw
     * @return true if the game is a draw, false otherwise
     */
    bool check_draw() const;
};

#endif // RULES_H