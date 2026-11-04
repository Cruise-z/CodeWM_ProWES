"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This demo is deterministic and printable once.
    
    Returns:
        The final CaroGame instance after all moves have been executed.
    """
    # Create a new game with default parameters (15x15 board, X starts)
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # These moves are chosen to create a horizontal line of 5 X's
    # on the 9th move by placing X in positions (0, 0) through (0, 8)
    moves = [
        (0, 0),  # X places at (0, 0)
        (1, 0),  # O places at (1, 0)
        (0, 1),  # X places at (0, 1)
        (1, 1),  # O places at (1, 1)
        (0, 2),  # X places at (0, 2)
        (1, 2),  # O places at (1, 2)
        (0, 3),  # X places at (0, 3)
        (1, 3),  # O places at (1, 3)
        (0, 4),  # X places at (0, 4) - completes line of 5, X wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().name}")