"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This demonstrates the core gameplay mechanics
    and win detection logic.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize the game with default 15x15 board and X as first player
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # These moves form a horizontal line for X: (7,0) through (7,4)
    moves = [
        (7, 0),  # X plays at row 7, column 0
        (6, 0),  # O plays at row 6, column 0
        (7, 1),  # X plays at row 7, column 1
        (6, 1),  # O plays at row 6, column 1
        (7, 2),  # X plays at row 7, column 2
        (6, 2),  # O plays at row 6, column 2
        (7, 3),  # X plays at row 7, column 3
        (6, 3),  # O plays at row 6, column 3
        (7, 4),  # X plays at row 7, column 4 - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")