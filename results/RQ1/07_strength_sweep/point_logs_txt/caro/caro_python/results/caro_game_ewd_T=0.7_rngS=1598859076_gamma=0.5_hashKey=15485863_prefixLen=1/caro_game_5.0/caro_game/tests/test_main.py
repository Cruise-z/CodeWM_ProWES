"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that the canonical demo runs correctly and produces expected outcome."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by X
    assert game.history()[-1].player == Player.X
    
    # Verify current player is still X (won game doesn't affect player)
    assert game.current_player() == Player.X
    
    # Verify no winner was assigned (should be set internally)
    assert game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game over."""
    game = run_demo()  # Creates a won game
    
    # Should fail with GameOverError before even checking bounds or emptiness
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Out of bounds row
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Out of bounds col
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Make first move
    game.move(7, 7)
    
    # Try to occupy same spot
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move sequence creates a horizontal win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # These are the canonical moves leading to horizontal X win at (7, 4)
    moves = [
        (7, 0),  # X first move (no win)
        (8, 0),  # O first move (no win)
        (7, 1),  # X second move (no win)
        (8, 1),  # O second move (no win)
        (7, 2),  # X third move (no win)
        (8, 2),  # O third move (no win)
        (7, 3),  # X fourth move (no win)
        (8, 3),  # O fourth move (no win)
        (7, 4),  # X fifth move (win!)
    ]
    
    # Play first 8 moves, verify no win after each
    for i in range(8):
        game.move(*moves[i])
        assert game.status() == Status.IN_PROGRESS
    
    # Play final move that creates the winning line
    game.move(*moves[8])
    
    # Should now be in X_WIN state
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset brings the game back to pristine initial state.""" 
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves to change state
    game.move(7, 7)
    game.move(8, 7) 
    game.move(7, 8)
    game.move(8, 8) 
    game.move(7, 9)
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    game.move(7, 3)
    
    # Save state to compare against
    orig_history_len = len(game.history())
    orig_status = game.status() 
    orig_current_player = game.current_player()
    orig_winner = game.winner()
    
    # Reset the game 
    game.reset()
    
    # All game data should be reset to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should revert to first player
    assert game.winner() is None
    assert game.history() == []
    assert game.board() == [[None] * 15 for _ in range(15)]