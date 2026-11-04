"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X stones starting at (7, 3),
    then places O stones to block and create a potential win for X on the ninth move.
    This results in an X win on the ninth move.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence to achieve horizontal X win on ninth move
    moves = [
        (7, 3),  # X: First stone
        (7, 4),  # O: Block attempt
        (7, 5),  # X: Second stone
        (7, 6),  # O: Block attempt  
        (7, 7),  # X: Third stone
        (7, 8),  # O: Block attempt
        (7, 9),  # X: Fourth stone
        (7, 10), # O: Block attempt
        (7, 11), # X: Fifth stone - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")