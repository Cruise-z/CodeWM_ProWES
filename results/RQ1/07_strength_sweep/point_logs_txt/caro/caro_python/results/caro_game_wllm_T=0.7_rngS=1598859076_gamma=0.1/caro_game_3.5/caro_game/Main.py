"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. All moves are valid and within bounds.
    
    Returns:
        The final CaroGame instance after executing all nine moves.
    """
    # Create a new game with default size (15) and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that results in a horizontal X win
    # These coordinates represent a horizontal line of 5 X's starting at (7, 0)
    moves: List[tuple[int, int]] = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - wins here
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as requested
    print(f"Status: {final_game.status().value}")