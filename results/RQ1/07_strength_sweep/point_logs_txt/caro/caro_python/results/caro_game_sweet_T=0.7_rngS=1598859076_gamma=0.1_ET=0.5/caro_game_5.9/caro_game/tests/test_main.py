"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that runtime wiring works and canonical nine-move sequence results in X win."""
    # Execute the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board state has X winning horizontally in first row
    board_state = final_game.board()
    # First row should have 5 X's in a row: [X, X, X, X, X, None, ...]
    expected_first_row = [Player.X] * 5 + [None] * 10
    assert board_state[0] == expected_first_row
    
    # Verify history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify moves in history are correct
    expected_moves = [
        (0, 0, Player.X),
        (1, 0, Player.O),
        (0, 1, Player.X),
        (1, 1, Player.O),
        (0, 2, Player.X),
        (1, 2, Player.O),
        (0, 3, Player.X),
        (1, 3, Player.O),
        (0, 4, Player.X),
    ]
    
    actual_moves = [(m.row, m.col, m.player) for m in final_game.history()]
    assert actual_moves == expected_moves


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to trigger a win (making the game end)
    moves_to_win = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - Win for X
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # At this point game should be won by X
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Reset the game for next test
    game.reset()
    
    # Test that InvalidMoveError is raised for out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col
    
    # Test that InvalidMoveError is raised for occupied cell (while still In Progress)
    game.move(0, 0)  # X
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Invalid: cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence correctly produces a horizontal win on the ninth move."""
    # Reset the game first, which handles edge case where prior calls might exist
    game = CaroGame()
    
    # List of moves where 9th move completes a horizontal 5-in-a-row for X
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - Should win!
    ]
    
    # None of the first 8 moves should win
    for i, (row, col) in enumerate(moves[:-1]):  # Skip last move temporarily
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Last move should win
    game.move(0, 4)  # X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves, which changes initial state
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # At this point history has 3 items and game is still In Progress
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # Reset should yield clear initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Reset board should be entirely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Current player should be set to first player
    assert game.current_player() == Player.X
    
    # Reset the game for next test iteration etc.
    game.reset()
    
    # Second reset should behave the same
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None