#ifndef RULES_H
#define RULES_H

// Forward declarations to avoid unnecessary includes
class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules();
    
    // Check if there is a win condition on the board
    // Returns:
    //   true if there is a win, false otherwise
    bool check_win() const;

private:
    // Private member variables can be added here if needed
    // For now, we only need the interface as specified in the design
};

#endif // RULES_H