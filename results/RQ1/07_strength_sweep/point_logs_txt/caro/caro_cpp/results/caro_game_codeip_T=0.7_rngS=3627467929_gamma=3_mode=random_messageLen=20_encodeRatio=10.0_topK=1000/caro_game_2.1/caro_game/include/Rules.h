#ifndef RULES_H
#define RULES_H

/**
 * Rules class handles the game rules for Tic Tac Toe
 * This class implements the core game logic for determining wins
 */
class Rules {
public:
    /**
     * Default constructor for Rules
     */
    Rules() = default;
    
    /**
     * Virtual destructor for Rules to ensure proper cleanup
     */
    virtual ~Rules() = default;
    
    /**
     * Delete copy constructor to prevent copying of Rules objects
     */
    Rules(const Rules&) = delete;
    
    /**
     * Delete assignment operator to prevent assignment of Rules objects
     */
    Rules& operator=(const Rules&) = delete;
    
    /**
     * Check if there is a winner in the current game state
     * @return true if there is a winner, false otherwise
     */
    virtual bool check_win() = 0;
};

#endif // RULES_H