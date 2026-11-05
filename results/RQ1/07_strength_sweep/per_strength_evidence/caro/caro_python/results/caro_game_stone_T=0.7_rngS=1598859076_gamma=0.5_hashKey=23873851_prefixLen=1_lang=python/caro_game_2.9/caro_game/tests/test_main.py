"""Test suite for the Caro game implementation.

This module verifies the correct behavior of the Caro game system through
automated tests that cover runtime wiring, core game mechanics, and error handling.
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Execute the demo
    final_game = run_demo()
    
    # Verify the final game state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that validation rules are enforced in correct order."""
    game = CaroGame(first_player=Player.X)
    
    # First move should be valid
    game.move(7, 7)
    
    # GameOverError should be raised immediately if we try to move when game is over
    # We'll simulate this by manually changing the status
    game._status = Status.X_WON
    
    with pytest.raises(GameOverError):
        game.move(7, 8)
    
    # Reset game
    game.reset()
    game.move(7, 7)
    
    # InvalidMoveError should be raised for out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Out of bounds
    
    # InvalidMoveError should be raised for occupied cells
    game.move(7, 8)  # This should be valid
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Verify initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Execute moves one by one
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins on 9th move
    ]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Verify no win before 9th move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
        
    # Play 9th move - should result in a win
    game.move(*moves[-1])  # Last move that causes X win
    
    # Verify win state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the last move was recorded correctly
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 2
    assert last_move.player == Player.X


def test_reset_behavior():
    """Test that the reset function properly restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 6)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Perform reset
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.board() == [[None] * 15 for _ in range(15)]
    
    # Verify board is empty
    for row in game.board():
        for cell in row:
            assert cell is None


def test_error_types():
    """Test that proper error types are raised in various situations."""
    game = CaroGame(first_player=Player.X)
    
    # Test that InvalidMoveError is raised for invalid coordinates
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(16, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 16)
    
    # Test that GameOverError is raised after game ends
    game = CaroGame(first_player=Player.X)
    
    # Fill board to create a draw
    for row in range(15):
        for col in range(15):
            if row == 7 and col == 7:
                continue  # Skip center to allow for playing
            game.move(row, col)
            
    # Try to move when board is full
    with pytest.raises(GameOverError):
        game.move(7, 7)
        
    # Also test that GameOverError is raised with a win
    game = CaroGame(first_player=Player.X)
    
    # Play until win
    moves_to_win = [
        (7, 6), (7, 7), (7, 5), (7, 8),
        (7, 4), (7, 9), (7, 3), (7, 10), (7, 2)
    ]
    for row, col in moves_to_win:
        game.move(row, col)
        
    assert game.status() == Status.X_WON
    
    # Try to move after win
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_game_history():
    """Test that game history correctly tracks all moves."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    test_moves = [
        (7, 7, Player.X),
        (7, 8, Player.O),
        (7, 6, Player.X),
    ]
    
    for row, col, player in test_moves:
        game.move(row, col)
        
        # Verify history is updated correctly
        history = game.history()
        assert len(history) == 3
        assert history[-1].row == row
        assert history[-1].col == col
        assert history[-1].player == player
        assert history[-1].player == game.current_player()
        
        # Verify we're alternating players correctly
        if len(history) == 2:
            assert history[-2].player == Player.X
            assert history[-1].player == Player.O
        elif len(history) == 3:
            assert history[-1].player == Player.X