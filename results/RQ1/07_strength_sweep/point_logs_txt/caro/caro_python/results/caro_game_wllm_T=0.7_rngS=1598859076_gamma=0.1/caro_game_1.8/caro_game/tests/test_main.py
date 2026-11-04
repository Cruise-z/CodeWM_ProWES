"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X winning
    
    # Attempting to make another move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that results in a horizontal win for X."""
    game = CaroGame()
    
    # Execute the canonical moves step by step
    # Move 1: X at (7, 3)
    game.move(7, 3)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 2: O at (7, 4) 
    game.move(7, 4)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 3: X at (7, 5)
    game.move(7, 5)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 4: O at (7, 6)
    game.move(7, 6)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 5: X at (7, 7)
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 6: O at (7, 8)
    game.move(7, 8)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 7: X at (7, 9)
    game.move(7, 9)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 8: O at (7, 10)
    game.move(7, 10)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 9: X at (7, 11) - completes a line of 5 X's horizontally
    game.move(7, 11)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert game.current_player() == Player.X  # Should not change after win


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    game = CaroGame()
    
    # Play some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset restores initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 1