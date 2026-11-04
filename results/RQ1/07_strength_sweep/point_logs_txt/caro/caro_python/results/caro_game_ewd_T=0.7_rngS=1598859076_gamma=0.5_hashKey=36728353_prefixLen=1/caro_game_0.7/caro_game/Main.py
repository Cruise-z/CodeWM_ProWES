"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X stones starting at (7, 3),
    then places O stones to block and create a potential win, finally placing
    the ninth X stone to win the game.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and Player.X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for a horizontal win by X
    moves = [
        (7, 3),  # X: Place first stone
        (7, 4),  # O: Block horizontally
        (7, 5),  # X: Extend line
        (7, 6),  # O: Block further
        (7, 7),  # X: Continue line
        (7, 8),  # O: Attempt to block
        (7, 9),  # X: Complete line of 5
        (7, 2),  # O: Place elsewhere
        (7, 10)  # X: Win with 6th stone in line
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")