"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board is not empty (some cells should be filled)
    board_state = final_game.board()
    assert any(any(cell is not None for cell in row) for row in board_state)


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and make moves to win
    game = CaroGame()
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    # Execute all moves to win
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now won
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS games."""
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
    game.move(7, 7)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy the same cell again


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in a horizontal X win on the ninth move."""
    game = CaroGame()
    
    # Track the state after each move
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    # Execute moves one by one and verify no win before ninth
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that no win occurs before the ninth move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
    
    # After ninth move, should have a win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Create a game and make some moves
    game = CaroGame()
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    # Make several moves to change the game state
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in a non-initial state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Verify reset restores clean initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board_state = game.board()
    assert all(all(cell is None for cell in row) for row in board_state)
    
    # Verify we can make a new move after reset
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1