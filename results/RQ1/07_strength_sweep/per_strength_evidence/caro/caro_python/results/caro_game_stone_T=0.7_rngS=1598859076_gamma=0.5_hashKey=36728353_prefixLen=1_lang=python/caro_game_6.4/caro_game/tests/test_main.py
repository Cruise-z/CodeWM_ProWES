""" Automated tests for the Caro game runtime and core rules.

These tests validate:
1. Runtime wiring: import and execution of Main.py
2. Core rule behaviors: validation precedence, win detection, reset
3. Error handling: GameOverError and InvalidMoveError conditions

Tests are deterministic and headless, requiring no I/O or external dependencies.
"""
import sys
from typing import List

# Test importing the required modules
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the runtime wiring works correctly and demonstrates a canonical win."""
    # Capture stdout for verification
    import io
    import contextlib
    
    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()

    # Verify output matches expectation
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', but got '{output}'"


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before other validation checks if the game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Play until win
    moves = [
        (7, 7), (7, 8), (7, 6), (7, 9), (7, 5),
        (7, 10), (7, 4), (7, 11), (7, 3)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Attempting another move should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected behavior


def test_validation_precedence_invalid_moves() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied positions on IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test moving out of bounds
    try:
        game.move(-1, 0)
        assert False, "Should have raised InvalidMoveError for out of bounds"
    except InvalidMoveError:
        pass  # Expected behavior

    try:
        game.move(15, 0)
        assert False, "Should have raised InvalidMoveError for out of bounds"
    except InvalidMoveError:
        pass  # Expected behavior

    try:
        game.move(0, -1)
        assert False, "Should have raised InvalidMoveError for out of bounds"
    except InvalidMoveError:
        pass  # Expected behavior

    try:
        game.move(0, 15)
        assert False, "Should have raised InvalidMoveError for out of bounds"
    except InvalidMoveError:
        pass  # Expected behavior

    # Test moving to an occupied position
    game.move(7, 7)  # First move is valid
    try:
        game.move(7, 7)  # Same position again
        assert False, "Should have raised InvalidMoveError for occupied position"
    except InvalidMoveError:
        pass  # Expected behavior

    # Verify the board hasn't changed
    assert game.board()[7][7] == Player.X
    assert game.history() == [Move(7, 7, Player.X)]


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win behavior."""
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 7),  # 1st: (7,7)
        (7, 8),  # 2nd: (7,8)
        (7, 6),  # 3rd: (7,6)
        (7, 9),  # 4th: (7,9)
        (7, 5),  # 5th: (7,5)
        (7, 10), # 6th: (7,10)
        (7, 4),  # 7th: (7,4)
        (7, 11), # 8th: (7,11)
    ]
    
    for i, (row, col) in enumerate(moves, 1):
        game.move(row, col)
        # After 7 and 8 moves, there shouldn't be a winner
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None

    # 9th move completes horizontal win for X
    last_move = (7, 3)
    game.move(*last_move)
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Last move should be recorded
    assert game.history()[-1].row == last_move[0]
    assert game.history()[-1].col == last_move[1]
    assert game.history()[-1].player == Player.X


def test_reset_behavior() -> None:
    """Test the reset functionality of the CaroGame restores clean initial state."""
    original_size = 15
    original_first_player = Player.X
    
    game = CaroGame(size=original_size, first_player=original_first_player)
    
    moves = [
        (7, 7), (7, 8),
        (7, 6),
        (7, 9), (7, 5),
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 5
    assert game.current_player() == Player.O
    
    # Now reset
    game.reset()

    # Verify the board is cleared
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify the rest is cleared/reset
    assert game.history() == []
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == original_first_player
    assert game._board.size == 15  # Ensures the size parameter is honored during reset