"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The game state is returned after all moves are applied.
    
    Returns:
        A CaroGame instance in X_WON status after nine moves.
    """
    # Create a new game with default 15x15 board and Player X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates are chosen to create a horizontal line of 5 X's on the first row
    moves: List[tuple[int, int]] = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - This completes a line of 5 and wins the game for X
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the final game state
    return game


if __name__ == "__main__":
    # Execute the demo
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")