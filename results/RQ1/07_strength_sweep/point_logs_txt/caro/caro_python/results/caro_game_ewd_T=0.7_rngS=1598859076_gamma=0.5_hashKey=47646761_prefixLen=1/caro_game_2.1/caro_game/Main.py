"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for X on the ninth move.
    This function performs exactly nine moves: 
    - X places at (7, 0) through (7, 4) 
    - O places at (7, 5) through (7, 6)
    - X places at (7, 7) through (7, 8)
    
    Returns:
        The game state after all nine moves have been executed.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # X places stones horizontally: (7,0) to (7,4)
    for col in range(5):
        game.move(7, col)
    
    # O places stones horizontally: (7,5) to (7,6)
    for col in range(5, 7):
        game.move(7, col)
    
    # X places stones horizontally: (7,7) to (7,8)
    for col in range(7, 9):
        game.move(7, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")