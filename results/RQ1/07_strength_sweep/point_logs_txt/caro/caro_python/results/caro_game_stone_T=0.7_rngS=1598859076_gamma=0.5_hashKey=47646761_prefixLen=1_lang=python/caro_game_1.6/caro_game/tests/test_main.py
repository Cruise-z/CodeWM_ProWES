"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board reflects the expected state
    board_state = final_game.board()
    assert board_state[0][0] == Player.X  # First move
    assert board_state[0][1] == Player.X  # Third move
    assert board_state[0][2] == Player.X  # Fifth move
    assert board_state[0][3] == Player.X  # Seventh move
    assert board_state[0][4] == Player.X  # Ninth move (winning move)
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the current player is still X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame()
    
    # Make moves to reach a win state
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(1, 1)  # O
    game.move(0, 2)  # X
    game.move(1, 2)  # O
    game.move(0, 3)  # X
    game.move(1, 3)  # O
    game.move(0, 4)  # X - win for X
    
    # Verify game is now won
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Row out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Column out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column out of bounds
    
    # Test occupied cell move
    game.move(0, 0)  # X
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in a horizontal win for X."""
    game = CaroGame()
    
    # Execute the canonical sequence
    moves = [
        (0, 0),  # X
        (1, 0),  # O  
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - completes five in a row horizontally
    ]
    
    # Execute each move and verify no win until the last
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        if i < 8:  # Before last move
            assert game.status() == Status.IN_PROGRESS
        else:  # After last move
            assert game.status() == Status.X_WON
    
    # Verify the winning position is correctly recorded
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify game state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None