"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new Caro game with default 15x15 board and Player.X going first
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in a horizontal win for X
    # These coordinates are chosen to form a horizontal line of 5 stones for X
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), (6, 8), (7, 9), (6, 9), (7, 10)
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