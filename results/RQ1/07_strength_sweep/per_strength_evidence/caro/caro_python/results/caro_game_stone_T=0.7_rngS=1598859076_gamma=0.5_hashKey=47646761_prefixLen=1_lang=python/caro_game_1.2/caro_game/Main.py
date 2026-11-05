"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This is a deterministic demonstration of the game
    engine's behavior.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # These moves are chosen to create a horizontal line of 5 X's
    # starting at (7, 0) and ending at (7, 4), with the ninth move
    # completing the fifth stone at (7, 4) to win
    moves = [
        (7, 0),  # X plays at (7, 0)
        (8, 0),  # O plays at (8, 0)
        (7, 1),  # X plays at (7, 1)
        (8, 1),  # O plays at (8, 1)
        (7, 2),  # X plays at (7, 2)
        (8, 2),  # O plays at (8, 2)
        (7, 3),  # X plays at (7, 3)
        (8, 3),  # O plays at (8, 3)
        (7, 4),  # X plays at (7, 4) - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")