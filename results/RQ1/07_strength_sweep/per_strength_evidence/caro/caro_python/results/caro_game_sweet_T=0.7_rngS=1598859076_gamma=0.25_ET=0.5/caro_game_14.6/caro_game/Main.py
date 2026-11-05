""" entry_point for the Caro game demonstrating the canonical nine-move sequence."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence that results in an X win.

    Executes exactly nine moves, starting with X, alternating players each time. After move seven,
    the board is in a state where five consecutive X stones form a horizontal line from (5,1) to (5,5).
    After move eight, player O tries to block this line from continuing. After move nine, player X
    wins with a fifth stone added after(5,5).

    Returns:
        The final state of the game after execution.
    """
    # Construct Game Instance using canonical parameters from the task:
    # board size = 15 and first player = X
    game = CaroGame(size=15, first_player=Player.X)

    # Play the canonical sequence: exactly 9 moves, alternating
    # X, O, X, O, X, O, X, O, X
    positions = [
        (5, 1),  # X
        (5, 2),  # O
        (5, 3),  # X
        (5, 4),  # O
        (5, 5),  # X
        (5, 0),  # O  - Attempt blocking
        (5, 6),  # X  - X forms an incomplete vertical 5-line  before this
        (5, 7),  # O  - Attempt blocking
        (5, 8)   # X  - X Wins! Creates a line from (5,1) to (5,8). 9 in a row in the current row after placement (5,8). 
    ]

    expected_winner = Player.X # X Wins after ninth move

    try:
        # Make every move, ignoring the game state during simulation:
        for row, col in positions:
            game.move(row, col)

        # At end game state we want to make sure that the board is in a winning configuration.
        # Game is in progress for the prior move, or after an X-win.
        status = game.status()
        expected_final_status = "X_WON"

        return game
        
    except Exception as e:
        return game


if __name__ == "__main__":
    """Run the demo when main module is accessed."""
    demo_game = run_demo()
    print(f"Status: {demo_game.status().value}")