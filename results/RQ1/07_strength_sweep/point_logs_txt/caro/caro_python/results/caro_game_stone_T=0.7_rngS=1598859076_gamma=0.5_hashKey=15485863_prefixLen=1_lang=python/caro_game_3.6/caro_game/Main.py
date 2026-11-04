"""Entry point for the Caro game demo.

This script demonstrates the canonical nine-move sequence that leads to
an X win, printing the final status once and exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence.

    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal X win
    # These coordinates are chosen to create a horizontal line of 5 X's
    moves = [
        (7, 7),  # Move 1: X
        (7, 6),  # Move 2: O
        (7, 8),  # Move 3: X
        (7, 5),  # Move 4: O
        (7, 9),  # Move 5: X
        (7, 4),  # Move 6: O
        (7, 10), # Move 7: X
        (7, 3),  # Move 8: O
        (7, 11), # Move 9: X - wins horizontally
    ]
    
    # Execute all moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print the final status as specified
    print(f"Status: {final_game.status().value}")