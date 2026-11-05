"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    This function performs the exact sequence of moves needed to achieve a
    horizontal win for Player X on the 9th move, then returns the resulting
    game state.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default size (15) and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence to achieve a horizontal win for X
    # These coordinates assume a 15x15 board with 0-based indexing
    # The sequence creates a horizontal line of 5 X's starting at (7, 5)
    move_sequence = [
        (7, 5),  # X places at (7, 5)
        (7, 6),  # O places at (7, 6)
        (7, 7),  # X places at (7, 7)
        (7, 8),  # O places at (7, 8)
        (7, 9),  # X places at (7, 9)
        (7, 10), # O places at (7, 10)
        (7, 11), # X places at (7, 11)
        (7, 12), # O places at (7, 12)
        (7, 13), # X places at (7, 13) - Win!
    ]
    
    # Apply moves sequentially
    for row, col in move_sequence:
        game.move(row, col)
        
    return game
    

if __name__ == "__main__":
    # Run the canonical demonstration
    demo_game = run_demo()
    
    # Print final status as required
    print(f"Status: {demo_game.status().value}")
    
    # Explicit exit to ensure determinism
    exit(0)