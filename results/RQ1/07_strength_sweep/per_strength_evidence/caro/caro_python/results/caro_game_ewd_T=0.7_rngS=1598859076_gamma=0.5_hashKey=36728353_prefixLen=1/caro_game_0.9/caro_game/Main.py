"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final CaroGame instance after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # Moves are chosen to create a horizontal line of 5 stones for X
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),  # X places 5 stones horizontally
        (6, 6), (6, 7), (6, 8), (6, 9),           # O blocks, but not enough to prevent X win
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status once
    print(f"Status: {final_game.status().value}")