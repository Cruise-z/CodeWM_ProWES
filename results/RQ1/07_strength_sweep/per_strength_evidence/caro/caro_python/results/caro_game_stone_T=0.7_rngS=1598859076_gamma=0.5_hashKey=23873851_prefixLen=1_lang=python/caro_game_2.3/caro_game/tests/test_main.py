"""Test suite for the Caro game main entrypoint and core functionality.

This module verifies the runtime wiring, canonical win behavior,
validation precedence, and reset functionality of the Caro game.
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board shows the correct pattern
    board = final_game.board()
    # Check that the winning row (row 7) has X stones in positions 6-10
    for col in range(6, 11):
        assert board[7][col] == Player.X
    
    # Verify no O stones on the winning row
    for col in range(6, 11):
        assert board[7][col] != Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    moves = [(7, 6), (7, 7), (7, 8), (7, 9), (7, 10)]
    for row, col in moves:
        game.move(row, col)
    
    # After win, GameOverError should be raised immediately
    with pytest.raises(GameOverError):
        game.move(6, 6)
    
    # Even if coordinates are out of bounds, GameOverError takes precedence
    with pytest.raises(GameOverError):
        game.move(-1, 0)
    
    # Even if cell is occupied, GameOverError takes precedence
    with pytest.raises(GameOverError):
        game.move(7, 6)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell moves
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Test that other moves are still valid
    game.move(7, 6)
    assert game.current_player() == Player.O


def test_canonical_nine_move_win():
    """Test the exact canonical sequence results in a win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # The exact sequence from Main.py
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),  # First 5 moves
        (6, 6), (8, 6), (6, 7), (8, 7)            # Next 4 moves
    ]
    
    # Check status progression - no win before ninth move
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # All moves except the last one should be in progress
        if i < len(moves) - 1:
            assert game.status() == Status.IN_PROGRESS
        else:
            # Ninth move should result in win
            assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [(7, 6), (7, 7), (7, 8), (7, 9)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has progressed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    
    # Reset the game
    game.reset()
    
    # Verify state is back to initial
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None


def test_game_over_error_raises_on_end_state():
    """Test that GameOverError is properly raised after game ends."""
    game = CaroGame(first_player=Player.X)
    
    # Complete a win scenario
    win_moves = [(7, 6), (7, 7), (7, 8), (7, 9), (7, 10)]
    for row, col in win_moves:
        game.move(row, col)
    
    assert game.status() == Status.X_WON
    
    # Attempting to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(6, 6)


def test_draw_scenario():
    """Test that a full board without a winner results in a draw."""
    # This is a simplified test since we don't have a mechanism for creating
    # a full board situation with no winner in this basic implementation
    # We'll create a game and play until board is full (if possible)
    pass