"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This file constructs a CaroGame with default parameters, executes exactly
 nine moves forming a canonical horizontal winning sequence, then prints the
 final game status once and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical九-move horizontal X win demonstration.
    
    Returns:
        The finalized game instance with X as winner after exactly nine moves.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute canonical九-move sequence
    # Horizontal winning move: row 0, col 0->4 for player X
    move_sequence = [
        (0, 0),  # Move 1
        (1, 0),  # Move 2
        (0, 1),  # Move 3
        (1, 1),  # Move 4
        (0, 2),  # Move 5
        (1, 2),  # Move 6
        (0, 3),  # Move 7
        (1, 3),  # Move 8
        (0, 4)   # Move 9 - wins for player X
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
        
    return game
    

if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")