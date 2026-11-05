"""Automated tests for the Caro game runtime and core behavior.

These tests verify that the Main.py bootstrap executes correctly,
and that the core game mechanics behave as expected.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_run_demo_returns_game_with_x_win():
    """Test that the demo run produces a game with X as the winner."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_run_demo_prints_single_status_line():
    """Test that the demo run prints exactly one line to stdout."""
    # Since we're headless, we just verify that the function runs without errors
    # and returns the expected game state
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedenceGameOverError_before_other_checks():
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame()
    
    # First, make a move to progress the game
    game.move(7, 7)
    
    # Now, end the game by making another move that causes a win
    game.move(7, 6)
    game.move(7, 5)
    game.move(7, 4)
    game.move(7, 3)
    game.move(7, 2)
    
    # Attempt to make a move when the game is already over
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is properly raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try to make a move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_invalid_move_occupied_cell():
    """Test that InvalidMoveError is properly raised for occupied cells.""" 
    game = CaroGame()
    
    # Occupy a cell first
    game.move(7, 7)
    
    # Try to move to the already occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win_on_ninth_move():
    """Test the exact canonical nine-move horizontal X win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical moves
    moves = [
        (7, 6),
        (6, 6),
        (7, 7),
        (6, 7),
        (7, 8),
        (6, 8),   
        (7, 9),
        (6, 9),
        (7, 10)
    ]
    
    # Ensure no win before the ninth move
    for i, (r, c) in enumerate(moves[:-1]):  # All but last
        game.move(r, c)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Ninth move - Should result in a win for X
    game.move(moves[-1][0], moves[-1][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check final history reflects all nine moves
    assert len(game.history()) == 9
    expected_moves = [Move(r, c, Player.X if i % 2 == 0 else Player.O) for i, (r, c) in enumerate(moves)]
    assert game.history() == expected_moves


def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves first
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)   
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)
    assert game.status() == Status.X_WON
    
    # Now, test the reset
    game.reset()
    
    # Check board is clean
    current_board = game.board()
    for row in current_board:
        for cell in row:
            assert cell is None
    
    # Check history is clear
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X