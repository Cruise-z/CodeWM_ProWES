"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal win for Player X on the ninth move.
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    moves = [
        (7, 5),  # X plays at row 7, col 5
        (7, 4),  # O plays at row 7, col 4
        (7, 6),  # X plays at row 7, col 6
        (7, 3),  # O plays at row 7, col 3
        (7, 7),  # X plays at row 7, col 7
        (7, 2),  # O plays at row 7, col 2
        (7, 8),  # X plays at row 7, col 8
        (7, 1),  # O plays at row 7, col 1
        (7, 9),  # X plays at row 7, col 9 - wins!
    ]
    
    # Execute all moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")