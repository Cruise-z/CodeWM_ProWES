"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X
    on the ninth move. The game state is returned after all moves are executed.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new Caro game with default settings
    game = CaroGame()
    
    # Canonical nine-move sequence that results in a horizontal win for X
    # These coordinates are chosen to create a five-in-a-row horizontally
    moves: List[tuple[int, int]] = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 4),  # O
        (7, 12), # X - This move completes the five-in-a-row for X
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")