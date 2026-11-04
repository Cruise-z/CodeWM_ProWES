"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This demo is deterministic and printable.
    
    Returns:
        The final CaroGame instance after executing the nine moves.
    """
    # Create a new game with default size (15) and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # These moves are chosen to create a horizontal line of 5 X's
    # on the 9th move by placing X at positions (7, 0) through (7, 4),
    # then placing O at (7, 5) as a counter-move (so that on the 9th move),
    # X places at (7, 6), creating a horizontal five-in-a-row.
    moves = [
        (7, 0),  # X move 1
        (7, 5),  # O move 2
        (7, 1),  # X move 3
        (7, 6),  # O move 4
        (7, 2),  # X move 5
        (7, 7),  # O move 6
        (7, 3),  # X move 7
        (7, 8),  # O move 8
        (7, 4),  # X move 9 - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status
    print(f"Status: {final_game.status().name}")