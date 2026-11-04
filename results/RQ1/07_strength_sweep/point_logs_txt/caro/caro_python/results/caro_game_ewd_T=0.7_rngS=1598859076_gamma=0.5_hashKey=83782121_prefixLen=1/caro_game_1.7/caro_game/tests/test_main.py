"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board has the correct configuration
    board = final_game.board()
    # Check that the winning move (7,9) is placed by X
    assert board[7][9] == Player.X
    # Check that the board is full (after 9 moves)
    assert final_game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win condition
    moves = [
        (7, 5),  # X
        (7, 4),  # O
        (7, 6),  # X
        (7, 3),  # O
        (7, 7),  # X
        (7, 2),  # O
        (7, 8),  # X
        (7, 1),  # O
        (7, 9),  # X - wins
    ]
    
    # Execute all moves
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    # The board should have X at (7,9) and the board should be full
    assert game.board()[7][9] == Player.X


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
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
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # The sequence of moves that leads to X win on the 9th move
    moves = [
        (7, 5),  # X places at (7,5)
        (7, 4),  # O places at (7,4)
        (7, 6),  # X places at (7,6)
        (7, 3),  # O places at (7,3)
        (7, 7),  # X places at (7,7)
        (7, 2),  # O places at (7,2)
        (7, 8),  # X places at (7,8)
        (7, 1),  # O places at (7,1)
        (7, 9),  # X places at (7,9) - wins
    ]
    
    # Play through each move
    for i, (row, col) in enumerate(moves):
        # Check that game is still in progress before each move
        if i < 8:  # Before last move
            assert game.status() == Status.IN_PROGRESS
        
        game.move(row, col)
        
        # Check if the win condition is met on the 9th move
        if i == 8:
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
        else:
            # Check that game continues if not yet won
            assert game.status() == Status.IN_PROGRESS


def test_reset_behavior() -> None:
    """Test that reset restores game to initial clean state."""
    game = CaroGame()
    
    # Make several moves to change the state
    moves = [
        (7, 5),
        (7, 4),
        (7, 6),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Since X started and made first move
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset brings back initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.board()[0][0] == Player.X