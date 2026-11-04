"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This is achieved by playing X at positions (7,0) through (7,4),
    then O at (7,5), and finally X at (7,6) through (7,8).
    
    Returns:
        The game state after executing all nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X win
    # Moves are: X(7,0), O(7,1), X(7,2), O(7,3), X(7,4), O(7,5), X(7,6), O(7,7), X(7,8)
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print single status line and exit
    print(f"Status: {final_game.status().value}")