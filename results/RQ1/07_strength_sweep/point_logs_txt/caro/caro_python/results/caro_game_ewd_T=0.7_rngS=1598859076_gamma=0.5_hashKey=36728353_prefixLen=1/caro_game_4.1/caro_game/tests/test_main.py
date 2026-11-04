"""Protocol-level pytest verifying runtime wiring and core rules."""

import sys
from typing import List

# Import required modules explicitly as per test plan
import Main
import caro
from caro.errors import GameOverError, InvalidMoveError
from caro.types import Player, Status


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import, construct, run demo, assert final status."""
    # Verify we can import everything cleanly
    assert hasattr(caro, 'CaroGame')
    assert hasattr(caro, 'Player')
    assert hasattr(caro, 'Status')
    assert hasattr(caro, 'Move')
    assert hasattr(caro, 'InvalidMoveError')
    assert hasattr(caro, 'GameOverError')

    # Run the demo
    final_game = Main.run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # Next player should be O
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = Main.run_demo()
    
    # After the demo (a win), attempting another move should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected

    # Create fresh game for bounds test
    game2 = caro.CaroGame()
    
    # Out of bounds should raise InvalidMoveError before status check
    try:
        game2.move(-1, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game2.move(15, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Attempting to place on an occupied cell
    game2.move(7, 5)  # First move valid
    try:
        game2.move(7, 5)  # Same cell again
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Verify the game state isn't changed
    assert game2.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence."""
    game = caro.CaroGame(first_player=Player.X)

    # Sequence that leads to an X win on ninth move
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7), (6, 7), (7, 8), (6, 8),
        (7, 9)  # Ninth move completes horizontal win for X
    ]

    # Play 8 moves and verify still in progress
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        expected_history_length = i + 1
        assert len(game.history()) == expected_history_length
        if i == 0:
            # First player should be X
            assert game.current_player() == Player.O
        else:
            # Current player should be alternating (since not a win)
            if i % 2 == 0:
                assert game.current_player() == Player.O
            else:
                assert game.current_player() == Player.X

    # Play ninth move and verify win
    last_row, last_col = moves[-1]
    game.move(last_row, last_col) 

    # Final game state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    last_move = game.history()[-1]
    assert last_move.row == last_row
    assert last_move.col == last_col
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    # Create and play game
    original_game = caro.CaroGame(first_player=Player.O)
    
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7)
    ]  # Five moves
    
    for row, col in moves:
        original_game.move(row, col)
    
    # Verify partial state
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 5
    assert original_game.current_player() == Player.X
    
    # Reset
    original_game.reset()
    
    # Verify reset state
    reset_game = original_game  # Same instance after reset
    assert reset_game.status() == Status.IN_PROGRESS
    assert len(reset_game.history()) == 0
    assert reset_game.winner() is None
    assert reset_game.current_player() == Player.O
    board_state = reset_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_error_paths() -> None:
    """Test error paths: ensure correct error types for various conditions."""
    from caro.errors import GameOverError, InvalidMoveError

    # GameOverError path
    win_game = caro.CaroGame()
    moves_to_win = [
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7), (6, 7), (7, 8), (6, 8),
        (7, 9)
    ]  # 9 moves to make X win
    for move in moves_to_win:
        win_game.move(*move)
    try:
        win_game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass

    # InvalidMoveError path for bounds
    bounded_game = caro.CaroGame()
    try:
        bounded_game.move(15, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass

    try:
        bounded_game.move(-1, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass

    try:
        bounded_game.move(0, -1)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass

    try:
        bounded_game.move(0, 15)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass

    # InvalidMoveError path for occupied
    bounded_game.move(7, 5)
    try:
        bounded_game.move(7, 5)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass

    # Verify the board hasn't changed
    board = bounded_game.board()
    for i in range(15):
        for j in range(15):
            if i == 7 and j == 5:
                assert board[i][j] == Player.X
            else:
                assert board[i][j] is None


def test_exact_print_output() -> None:
    """Test that the demo results in exactly one print to stdout."""
    import io
    import contextlib

    # Capture print output from main module run
    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        final_game = Main.run_demo()
        output = f.getvalue()
    
    expected_output = "Status: X_WON\n"
    
    # Verify output matches exactly  
    assert output == expected_output
    
    # Verify final state
    assert final_game.status() == Status.X_WON