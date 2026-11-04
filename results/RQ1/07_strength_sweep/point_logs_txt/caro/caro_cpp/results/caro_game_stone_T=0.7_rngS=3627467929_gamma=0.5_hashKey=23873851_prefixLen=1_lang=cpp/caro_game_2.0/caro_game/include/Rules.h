#ifndef RULES_H
#define RULES_H

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    // Check if there is a winner in the current game state
    // Returns true if there is a win, false otherwise
    bool check_win() const;
};

#endif // RULES_H