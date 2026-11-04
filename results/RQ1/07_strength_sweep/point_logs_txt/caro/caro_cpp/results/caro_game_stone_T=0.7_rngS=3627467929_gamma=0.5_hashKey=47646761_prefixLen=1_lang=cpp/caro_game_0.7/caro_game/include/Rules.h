#ifndef RULES_H
#define RULES_H

// Forward declaration to avoid circular dependency
class Player;

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    // Check if there is a winner
    // Returns true if there is a win, false otherwise
    bool check_win() const;
};

#endif // RULES_H