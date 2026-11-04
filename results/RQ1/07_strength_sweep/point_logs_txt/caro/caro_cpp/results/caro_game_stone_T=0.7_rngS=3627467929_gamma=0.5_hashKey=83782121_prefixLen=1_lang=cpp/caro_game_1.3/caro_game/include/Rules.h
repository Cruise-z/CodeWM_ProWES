#ifndef RULES_H
#define RULES_H

// Forward declarations to avoid circular dependencies
class Player;

class Rules {
public:
    // Check if there is a winner
    // Returns true if there is a winning condition, false otherwise
    bool check_win() const;
    
    // Default constructor
    Rules() = default;
    
    // Default destructor
    ~Rules() = default;
};

#endif // RULES_H