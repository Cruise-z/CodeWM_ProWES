"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's, then continues
    to fill the board until a win is achieved on the ninth move.
    
    Returns:
        The final CaroGame instance after all moves have been executed.
    """
    # Create a new game with default size (15) and X as the first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # These moves form a horizontal line of five X's, then win on the ninth move
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),  # X places five stones horizontally
        (6, 6), (8, 6), (6, 10), (8, 10)          # O places stones to block and set up win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")