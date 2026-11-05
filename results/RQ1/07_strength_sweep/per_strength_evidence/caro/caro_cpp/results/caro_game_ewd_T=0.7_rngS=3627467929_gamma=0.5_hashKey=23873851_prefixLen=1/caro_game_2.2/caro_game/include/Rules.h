#ifndef RULES_H
#define RULES_H

/**
 * Rules class handles the game rules logic
 */
class Rules {
public:
    /**
     * Constructor for Rules
     */
    Rules();
    
    /**
     * Destructor for Rules
     */
    ~Rules();
    
    /**
     * Check if there is a winner on the board
     * @return true if there is a win, false otherwise
     */
    bool check_win() const;
};

#endif // RULES_H