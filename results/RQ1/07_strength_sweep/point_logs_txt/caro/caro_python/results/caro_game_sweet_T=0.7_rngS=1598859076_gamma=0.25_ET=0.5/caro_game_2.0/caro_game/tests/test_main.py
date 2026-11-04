"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # Run the demo
    final_game = run_demo()
    
    # Verify the game state is terminal
    assert final_game.status() == Status.X_WON
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][0] == Player.X  # First X move
    assert board_state[7][4] == Player.X  # Winning X move
    assert board_state[8][0] == Player.O  # First O move
    assert board_state[8][3] == Player.O  # Last O move


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Play until game ends
    moves = [
        (7, 0),  # X
        (8, 0),  # O
        (7, 1),  # X
        (8, 1),  # O
        (7, 2),  # X
        (8, 2),  # O
        (7, 3),  # X
        (8, 3),  # O
        (7, 4),  # X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)
    
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions during IN_PROGRESS games."""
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
    
    # Test occupied cell move
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to same occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play first 8 moves without winning
    moves = [
        (7, 0),  # X
        (8, 0),  # O
        (7, 1),  # X
        (8, 1),  # O
        (7, 2),  # X
        (8, 2),  # O
        (7, 3),  # X
        (8, 3),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        
        # Game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move - this should result in a win for X
    game.move(7, 4)  # X wins
    
    # Verify game state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Play some moves
    moves = [
        (7, 0),  # X
        (8, 0),  # O
        (7, 1),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify game state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should be first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None