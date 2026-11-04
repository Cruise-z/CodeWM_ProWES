"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The game is printed once and then exits.
    
    Returns:
        The final CaroGame instance after all moves have been executed.
    """
    # Create a new game with default size (15) and X as the first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for a horizontal win by X
    # These coordinates represent a horizontal line of 5 stones starting at (7, 0)
    moves = [
        (7, 0),  # X first
        (7, 1),  # O second
        (7, 2),  # X third
        (7, 3),  # O fourth
        (7, 4),  # X fifth
        (7, 5),  # O sixth
        (7, 6),  # X seventh
        (7, 7),  # O eighth
        (7, 8),  # X ninth - wins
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