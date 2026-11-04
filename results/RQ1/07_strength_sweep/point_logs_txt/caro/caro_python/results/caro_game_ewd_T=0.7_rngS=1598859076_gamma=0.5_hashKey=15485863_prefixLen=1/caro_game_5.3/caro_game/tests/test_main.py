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
    
    # Verify that the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify current player is still Player.X (no more moves after win)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations on finished games."""
    game = run_demo()  # Creates a game ending in X_WIN
    
    # Attempting a move after game over should immediately raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # assuming 15x15 board
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # assuming 15x15 board
        
    # Test move on already occupied cell (should raise InvalidMoveError)
    game.move(7, 7)  # Make first move successfully
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to play again at same position


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence leads to horizontal X win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Define canonical moves as in the original Main.py
    moves = [
        (7, 7),  # X plays at (7, 7) 
        (7, 6),  # O plays at (7, 6)
        (7, 8),  # X plays at (7, 8) 
        (7, 5),  # O plays at (7, 5)
        (7, 9),  # X plays at (7, 9) 
        (7, 4),  # O plays at (7, 4)
        (7, 10), # X plays at (7, 10) 
        (7, 3),  # O plays at (7, 3)
        (7, 11), # X plays at (7, 11) - wins horizontally
    ]

    # Play first 8 moves, verify no win occurs
    for i in range(8):
        game.move(*moves[i])
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None

    # Play ninth and final move that causes X win  
    game.move(*moves[8])
    
    # Assert that we have a win now
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly these 9 moves
    assert len(game.history()) == 9
    
    # Final board should reflect the last X placement 
    board_snapshot = game.board()
    assert board_snapshot[7][11] == Player.X


def test_reset_behavior():
    """Ensure reset brings back initial clean state."""
    game = run_demo()  # Get a game with 9 moves already made
    
    # Reset the game to pristine state
    game.reset()
    
    # Board should be completely empty
    board_snapshot = game.board()
    for row in range(15):
        for col in range(15):
            assert board_snapshot[row][col] is None

    # History should be cleared
    assert game.history() == []
    
    # Winner should be None
    assert game.winner() is None

    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player (Player.X)
    assert game.current_player() == Player.X