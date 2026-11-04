"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new Caro game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    moves = [
        (7, 6),  # X places at (7,6)
        (7, 5),  # O places at (7,5)
        (7, 7),  # X places at (7,7)
        (7, 4),  # O places at (7,4)
        (7, 8),  # X places at (7,8)
        (7, 3),  # O places at (7,3)
        (7, 9),  # X places at (7,9)
        (7, 2),  # O places at (7,2)
        (7, 10), # X places at (7,10) - This completes a line of 5 for X and wins
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the status once as required
    print(f"Status: {final_game.status().value}")