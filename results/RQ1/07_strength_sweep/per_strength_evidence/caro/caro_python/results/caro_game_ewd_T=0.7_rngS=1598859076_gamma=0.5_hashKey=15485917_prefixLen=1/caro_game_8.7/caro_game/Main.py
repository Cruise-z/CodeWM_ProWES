"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This file implements the entry point for the Caro game demonstration.
It constructs a CaroGame with default parameters, executes exactly nine moves,
and then outputs the final game status before exiting deterministically.

No user interaction, networking, or filesystem access is performed.
"""

from caro import CaroGame, Player


def main() -> None:
    """Execute the canonical九-move sequence and report final game status."""
    # Initialize game with default parameters (15x15 board, X plays first)
    game = CaroGame()
    
    # Execute canonical九-move sequence to achieve horizontal X win:
    # Move positions are hardcoded for determinism
    canonical_sequence = [
        (7, 6),  # Player X
        (7, 4),  # Player O  
        (7, 7),  # Player X
        (7, 3),  # Player O
        (7, 8),  # Player X
        (7, 2),  # Player O
        (7, 9),  # Player X
        (7, 1),  # Player O
        (7, 10), # Player X - wins here
    ]
    
    # Play through all nine moves without exception-handling
    for row, col in canonical_sequence:
        game.move(row, col)
        
    # Final output - single status report as per specification
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    main()