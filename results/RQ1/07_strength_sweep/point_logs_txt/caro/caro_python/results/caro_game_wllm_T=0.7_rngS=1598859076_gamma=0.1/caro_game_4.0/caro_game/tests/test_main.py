"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly enforced: GameOverError before other checks."""
    game = CaroGame()
    
    # Make moves to reach a win condition for X
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    game.move(7, 10) # O
    game.move(7, 11) # X - wins here
    
    # At this point, game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting any move now should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is correctly raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row (beyond board size)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column (beyond board size)
    
    # Test occupied cell move (during IN_PROGRESS)
    game.move(7, 7)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence that results in a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Move sequence that leads to horizontal win for X
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins here
    ]
    
    # Execute each move step by step and verify the state
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Before the ninth move, game should still be in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # On the ninth move, X should win horizontally
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    game.move(7, 5)  # X
    
    # Verify game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset restores clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None] * 15 for _ in range(15)]