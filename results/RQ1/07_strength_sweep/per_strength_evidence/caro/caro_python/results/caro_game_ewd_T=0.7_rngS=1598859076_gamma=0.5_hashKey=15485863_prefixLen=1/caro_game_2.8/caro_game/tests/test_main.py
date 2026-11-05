"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and ends in X_WIN."""
    # Run the demo which should result in X winning
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board shows the expected configuration for a win
    board = final_game.board()
    # Check that the winning sequence is present
    for i in range(5):
        assert board[7][i] == Player.X
    # Verify that O didn't interfere
    assert board[8][0] == Player.O
    assert board[8][1] == Player.O
    assert board[8][2] == Player.O
    assert board[8][3] == Player.O
    
    # Verify history length is exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move in history is the winning move
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to get to the canonical win position (after 8 moves)
    moves = [
        (7, 0),  # X plays at (7, 0)
        (8, 0),  # O plays at (8, 0)
        (7, 1),  # X plays at (7, 1)
        (8, 1),  # O plays at (8, 1)
        (7, 2),  # X plays at (7, 2)
        (8, 2),  # O plays at (8, 2)
        (7, 3),  # X plays at (7, 3)
        (8, 3),  # O plays at (8, 3)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # At this point, game should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Make the winning move (should end the game)
    game.move(7, 4)
    assert game.status() == Status.X_WON
    
    # Now try making another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_invalid_move_errors_during_game() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Make first move (should succeed)
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    
    # Try to play out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col

    # Try to play on an occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state.""" 
    game = CaroGame()
    
    # Make several moves to change the state
    game.move(7, 7)  # X plays
    game.move(8, 7)  # O plays
    
    # Verify state has changed from initial
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset brings back initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should revert to first player
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]