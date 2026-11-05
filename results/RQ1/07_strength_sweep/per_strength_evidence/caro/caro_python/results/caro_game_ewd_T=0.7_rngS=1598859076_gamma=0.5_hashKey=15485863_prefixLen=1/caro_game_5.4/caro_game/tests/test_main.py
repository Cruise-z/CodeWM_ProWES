"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that the canonical demo runs correctly and results in X_WIN."""
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the canonical moves
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify that the last move (7, 11) was indeed played by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence():
    """Test that GameOverError is raised before other validations on finished games."""
    game = run_demo() # Creates game with X win after 9 moves
    
    # At this point the game should be over with X_WIN status
    assert game.status() == Status.X_WON
    
    # Attempts to play should raise GameOverError before other checks
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out of bounds moves 
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0) # assuming 15x15 board default
    
    # Test playing on an occupied cell
    game.move(7, 7) # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7) # Should fail as it's already occupied


def test_reset_behavior():
    """Test that reset cleans the board and restores initial state.""" 
    game = run_demo() # Start with canonical game ending in X win
    
    # Verify pre-reset state
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    game.reset() # Reset the game
    
    # Post-reset verification
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should revert to first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be completely empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None