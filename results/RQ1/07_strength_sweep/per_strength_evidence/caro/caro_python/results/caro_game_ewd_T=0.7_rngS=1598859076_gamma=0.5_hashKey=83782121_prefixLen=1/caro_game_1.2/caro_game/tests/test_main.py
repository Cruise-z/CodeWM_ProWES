"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the game is in the expected final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play it to completion
    game = CaroGame()
    
    # Play moves to get to a win state (we'll just make a simple win)
    # X wins by making a horizontal line at row 7
    moves = [
        (7, 5),  # X
        (6, 5),  # O
        (7, 4),  # X
        (6, 4),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 1),  # X - creates 5 in a row 
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Make first move
    game.move(7, 7)
    
    # Try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a game
    game = CaroGame(first_player=Player.X)
    
    # The sequence from the main.py demo
    moves = [
        (7, 5),  # X first move
        (7, 6),  # O second move
        (7, 4),  # X third move
        (7, 7),  # O fourth move
        (7, 3),  # X fifth move
        (7, 8),  # O sixth move
        (7, 2),  # X seventh move
        (7, 9),  # O eighth move
        (7, 1),  # X ninth move - creates 5-in-a-row horizontally
    ]
    
    # Play through moves and verify no win before 9th
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that we haven't won before the 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # 9th move should result in win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Final verification
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Create and play a game
    game = CaroGame()
    
    # Play some moves to change the state
    game.move(7, 7)
    game.move(6, 6)
    game.move(5, 5)
    
    # Verify game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify reset behavior
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(0, 0)
    assert len(game.history()) == 1
    assert game.current_player() == Player.O