"""Automated tests for the Caro game main module and core functionality."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to create a win for X
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    game.move(7, 2)  # X
    game.move(7, 9)  # O
    game.move(7, 1)  # X - wins
    
    # Verify game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col
    
    # Test occupied cell move
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Positions for the canonical horizontal win sequence
    moves = [
        (7, 5),  # X first
        (7, 6),  # O second
        (7, 4),  # X third
        (7, 7),  # O fourth
        (7, 3),  # X fifth
        (7, 8),  # O sixth
        (7, 2),  # X seventh
        (7, 9),  # O eighth
        (7, 1),  # X ninth - creates horizontal win
    ]
    
    # Execute moves and verify intermediate states
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that game is still in progress until the ninth move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        else:
            # Ninth move should result in X winning
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]