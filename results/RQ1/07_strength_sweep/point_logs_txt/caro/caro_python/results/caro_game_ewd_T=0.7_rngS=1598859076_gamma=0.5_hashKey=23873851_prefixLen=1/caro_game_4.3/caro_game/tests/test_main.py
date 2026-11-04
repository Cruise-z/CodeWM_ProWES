"""Automated tests verifying the Caro game implementation and runtime behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the move history contains exactly nine moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was at the correct position to create a win
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 11
    assert last_move.player == Player.X
    

def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until we reach a win state
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10)]
    for row, col in moves:
        game.move(row, col)
    
    # After win, subsequent moves must fail with GameOverError regardless
    # of whether the move would otherwise be valid
    with pytest.raises(GameOverError):
        game.move(7, 11)  # Would be valid normally
    
    # Even if we play on a different position, it should still raise GameOverError 
    with pytest.raises(GameOverError):
        game.move(0, 0)  # Would be valid but game already over
    

def test_invalid_move_errors() -> None:
    """Test various invalid move scenarios raise InvalidMoveError during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid column
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column
        
    # Try to move to occupied cell
    game.move(7, 7)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to occupy same cell again


def test_canonical_nine_move_win() -> None:
    """Test that the canonical sequence results in a win specifically on the 9th move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves, should remain in progress
    canonical_moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10)]
    for i, (row, col) in enumerate(canonical_moves):
        game.move(row, col)
        # Verify it's still in progress for each move
        assert game.status() == Status.IN_PROGRESS
    
    # On the 9th move, expect an X win
    game.move(7, 11)
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that a game can be properly reset to initial state."""
    # Start with a demo
    game = run_demo()
    
    # Verify it's in a completed state
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    # Reset should clear everything
    game.reset()
    
    # After reset, game state should be pristine
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    
    # Board should be completely empty
    board_snapshot = game.board()
    assert all(cell is None for row in board_snapshot for cell in row)
    
    # Subsequent moves should work
    game.move(7, 7)  
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS