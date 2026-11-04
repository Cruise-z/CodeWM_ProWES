"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board state reflects the win
    board_state = final_game.board()
    # Check that the winning line is correctly placed
    for col in range(3, 8):
        assert board_state[7][col] == Player.X


def test_validation_precedence():
    """Test that validation errors occur in the correct order: GameOverError before others."""
    game = CaroGame()
    
    # First, make a few valid moves to get into IN_PROGRESS state
    game.move(7, 3)
    game.move(7, 0)
    game.move(7, 4)
    
    # Verify we are IN_PROGRESS 
    assert game.status() == Status.IN_PROGRESS
    
    # Attempt to make another move - should succeed
    game.move(7, 5)
    
    # Now mark game as over (by winning) by making a move that triggers win
    game.move(7, 6)  # X wins horizontally at this point
    assert game.status() == Status.X_WON
    
    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 7)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately."""
    game = CaroGame()
    
    # Invalid: move out of bounds - negative coordinate  
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Invalid: move out of bounds - too large
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming size 15; index 15 is out of bounds
    
    # Invalid: move to occupied cell (make first move then try again)
    game.move(7, 3)
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that leads to horizontal win."""
    game = run_demo()
    
    # At 8 moves, game should still be IN_PROGRESS 
    assert game.status() == Status.IN_PROGRESS
    
    # At 9 moves, game should end in X_WON
    assert game.status() == Status.X_WON
    
    # Last move should be (7, 7) which results in X winning
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 7
    assert last_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores clean state."""
    game = CaroGame()
    
    # Make some moves to change the initial state
    game.move(7, 3)
    game.move(7, 0) 
    game.move(7, 4) 
    
    # Reset the game
    game.reset()
    
    # After reset, state should be back to initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be fully empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X