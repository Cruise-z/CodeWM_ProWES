"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after executing all moves.
    """
    # Initialize the game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # Each move places an X stone in a line
    moves: List[tuple[int, int]] = [
        (7, 3),  # First move
        (7, 4),  # Second move
        (7, 5),  # Third move
        (7, 6),  # Fourth move
        (7, 7),  # Fifth move
        (7, 2),  # Sixth move (extends the line)
        (7, 8),  # Seventh move (extends the line)
        (7, 1),  # Eighth move (extends the line)
        (7, 9),  # Ninth move (winning move, completes five in a row)
    ]
    
    # Execute each move
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status
    print(f"Status: {final_game.status().value}")