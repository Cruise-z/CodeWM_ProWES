#ifndef RULES_H
#define RULES_H

class Rules {
public:
    Rules();
    ~Rules();
    
    /**
     * Check if there is a winner in the current game state
     * @return true if there is a winner, false otherwise
     */
    bool check_win() const;
};

#endif // RULES_H