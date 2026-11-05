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
        (7, 6),  # X places at center-left
        (7, 7),  # O places at center
        (7, 5),  # X places at center-right
        (7, 8),  # O places at center-right
        (7, 4),  # X places at center-left
        (7, 9),  # O places at center-right
        (7, 3),  # X places at center-left
        (7, 10), # O places at center-right
        (7, 2),  # X places at center-left - this should complete a line of 5 and win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status of the game
    print(f"Status: {final_game.status().value}")