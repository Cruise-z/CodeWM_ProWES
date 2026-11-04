"""
Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move sequence that results in
an X win, following the exact sequence specified in the requirements.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """
    Execute the canonical nine-move demo sequence and print the final result.
    
    This function follows these steps:
    1. Constructs a CaroGame with default parameters (15x15 board, X begins)
    2. Plays exactly nine moves that result in a horizontal win for X
    3. Prints a single line showing the final game status
    4. Exits cleanly
    
    The move sequence is hardcoded to ensure deterministic behavior:
    - X places at (0, 0), then at (0, 1), then at (0, 2), then at (0, 3)
    - O responds at (1, 0), then at (1, 1), then at (1, 2), then at (1, 3)  
    - X places at (0, 4) - completing the five-in-a-row for X and triggering a win
    """
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0),  # X move 1
        (1, 0),  # O move 1  
        (0, 1),  # X move 2
        (1, 1),  # O move 2
        (0, 2),  # X move 3
        (1, 2),  # O move 3
        (0, 3),  # X move 4
        (1, 3),  # O move 4
        (0, 4),  # X move 5 - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print final result as required
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()