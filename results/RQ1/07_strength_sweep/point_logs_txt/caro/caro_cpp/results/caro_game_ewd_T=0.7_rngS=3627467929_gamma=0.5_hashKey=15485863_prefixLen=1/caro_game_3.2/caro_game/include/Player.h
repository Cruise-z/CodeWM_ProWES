#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid circular dependencies
class Rules;

class Player {
public:
    // Constructor
    Player();
    
    // Destructor
    ~Player();
    
    // Place a mark at the specified position
    // Returns true if placement was successful, false otherwise
    bool place_mark(int position);

private:
    // Player identifier (could be used for different strategies or states)
    int player_id_;
};

#endif // PLAYER_H