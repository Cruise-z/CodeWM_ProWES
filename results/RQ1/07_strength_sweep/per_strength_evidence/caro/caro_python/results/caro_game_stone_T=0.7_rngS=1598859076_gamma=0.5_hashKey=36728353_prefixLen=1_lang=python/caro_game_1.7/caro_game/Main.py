"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X stones starting at (7, 3)
    followed by four more moves to complete the nine-move sequence.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # Moves: (7,3), (7,4), (7,5), (7,6), (7,7), (7,2), (7,1), (7,0), (7,8)
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
        (7, 2), (7, 1), (7, 0), (7, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")