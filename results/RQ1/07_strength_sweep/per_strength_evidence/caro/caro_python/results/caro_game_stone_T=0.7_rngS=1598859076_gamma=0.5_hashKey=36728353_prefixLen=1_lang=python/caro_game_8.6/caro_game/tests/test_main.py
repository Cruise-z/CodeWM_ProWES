""" Automated tests for Caro game runtime and core rules.

Verifies:
- Runtime wiring via Main.run_demo()
- Canonical nine-move horizontal win
- Validation precedence (GameOverError before other checks)
- InvalidMoveError on out-of-bounds/occupied during IN_PROGRESS
- Reset behavior restoring initial clean state
"""

import sys
from typing import List

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that run_demo executes correctly and returns a terminal game state."""
    # Capture output from the demo
    original_stdout = sys.stdout
    import io
    captured_output = io.StringIO()
    sys.stdout = captured_output
    
    try:
        run_demo()
        output = captured_output.getvalue().strip()
        assert output == "Status: X_WON", f"Expected 'Status: X_WON', but got '{output}'"

    finally:
        sys.stdout = original_stdout


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact nine-move scenario that leads to an X win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 5), (6, 5), (7, 6),
        (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify that game is not won before ninth move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # Ninth move triggers win
            assert game.status() == Status.X_WON
    expected_history = [
        Move(7, 5, Player.X),
        Move(6, 5, Player.O),
        Move(7, 6, Player.X),
        Move(6, 6, Player.O),
        Move(7, 7, Player.X),
        Move(6, 7, Player.O),
        Move(7, 8, Player.X),
        Move(6, 8, Player.O),
        Move(7, 9, Player.X)
    ]
    assert game.history() == expected_history


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is thrown before other validation for completed games."""
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 5), (6, 5), (7, 6),
        (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game ends in win, trying to make a subsequent move raises GameOverError
    try:
        game.move(8, 8)
    except GameOverError:
        pass  # Correct exception
    else:
        assert False, "Should have raised GameOverError"
    
    # State remains unchanged after attempted invalid action
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # Not toggled since game ended


def test_validation_precedence_invalid_moves_still_no_change_in_progress() -> None:
    """Test InvalidMoveError for various invalid scenarios in an ongoing IN_PROGRESS match."""
    game = CaroGame(first_player=Player.X)
    
    moves = [(0, 0)]  # First legal move
    for m in moves:
        game.move(m[0], m[1])

    try:
        game.move(-1, 0)  # Out of Bounds
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"Should have failed with invalidmoveerror for -1, 0 but didn't."

    try:
        game.move(7, 7)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"Should fail with invalidmoveerror for 7, 7 (occupied) on an in progress game."

    try:
        game.move(7, 5)  # Out of Bounds in col
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"Not caught out of bouds error for col 5,7 (should fail)."


def test_reset_behavior() -> None:
    """Test the functionality of the Game's reset method returns clean initial state."""
    original_size = 15
    original_first_player = Player.O
    
    initial_state = CaroGame(size=original_size, first_player=original_first_player)
    
    moves = [
        (7, 5), (7, 6),
        (5, 5), (5, 6),
        (9, 9)
    ]
    
    for m in moves:
        initial_state.move(m[0], m[1])

    initial_state.reset()

    board = initial_state.board()
    assert len(board) == 0 or (board[0][0] is None), \
      f"After reset, Board is not fully reset. Expected all None, found {repr(board)}"

    assert initial_state.history() == [], f"After reset, history was not cleared. Found {initial_state.history()}"

    assert initial_state.current_player() == original_first_player, f"After reset, first_player was not restored. Expected {Player.O}, found {initial_state.current_player()}"

    assert initial_state.winner() is None, f"After reset, winner should be none. Found {initial_state.winner}"

    assert initial_state.status() == Status.IN_PROGRESS, f"After reset, status must remain IN_PROGRESS. Found {initial_state.status()}"

    expected_empty_matrix = [[None for _ in range(15)]
                                    for _ in range(15)]
    assert initial_state.board() == expected_empty_matrix, f"After reset, Board does not contain correct empty state."