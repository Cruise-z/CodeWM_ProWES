"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X
    on the ninth move. The game state is returned for verification
    by tests or other consumers.

    Returns:
        The game state after executing all nine moves.
    """
    # Construct game with default 15x15 board and Player X going first
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates are chosen to create a horizontal line of 5 stones
    # starting from position (7, 3) and ending at (7, 7) for Player X
    moves: List[tuple[int, int]] = [
        (7, 3),  # X
        (7, 0),  # O
        (7, 4),  # X
        (7, 1),  # O
        (7, 5),  # X
        (7, 2),  # O
        (7, 6),  # X
        (6, 0),  # O
        (7, 7),  # X - This completes the line of 5 and wins the game
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print result status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")