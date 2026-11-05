"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to produce a horizontal win for Player X on the ninth move.
    The board is 15x15 with Player X starting first.
    
    Returns:
        The game state after executing all nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These moves are chosen to create a line of 5 X stones in a row 
    # without allowing O to block on the fourth move
    moves: List[tuple[int, int]] = [
        (7, 6),  # X plays at center-left
        (7, 7),  # O plays adjacent to X
        (7, 5),  # X plays left of first X
        (7, 8),  # O plays adjacent to second X
        (7, 4),  # X plays left of second X
        (7, 9),  # O plays adjacent to third X
        (7, 3),  # X plays left of third X
        (7, 10), # O plays adjacent to fourth X
        (7, 2)   # X plays left of fourth X - now X has 5 in a row!
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the final state for testing purposes
    return game


if __name__ == "__main__":
    # Execute the demo sequence
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")