"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The game state is returned after all moves are executed.
    
    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Create a new game with default 15x15 board and Player X going first
    game = CaroGame()
    
    # Canonical nine-move sequence that results in a horizontal X win
    # These coordinates represent a horizontal line of 5 X's starting at (7, 0)
    moves: List[tuple[int, int]] = [
        (7, 0),  # X
        (8, 0),  # O
        (7, 1),  # X
        (8, 1),  # O
        (7, 2),  # X
        (8, 2),  # O
        (7, 3),  # X
        (8, 3),  # O
        (7, 4),  # X - This completes a horizontal line of 5 and wins the game
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")