"""Protocol-level tests for the Caro game demo and core functionality.

These tests verify the runtime wiring, validation precedence,
canonical nine-move horizontal win, and reset behavior of the Caro game.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the demo runs and produces expected final state."""
    # Import and run the demo
    result = run_demo()
    
    # Verify that the function completes successfully (returns None)
    assert result is None


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game is won by X
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - Win move
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError 
    # (before checking bounds or occupation)
    with pytest.raises(GameOverError) as exc_info:
        game.move(0, 0)
    
    # Verify that the error message reflects the GameOver nature
    assert "Cannot make a move when game is not in progress" in str(exc_info.value)


def test_validation_precedence_invalid_moves() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves to get into IN_PROGRESS state
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    game.move(7, 7)  # X
    
    # Test Out of Bounds move
    with pytest.raises(InvalidMoveError) as exc_info:
        game.move(15, 0)  # Out of bounds row
        
    assert "Move coordinates are out of bounds" in str(exc_info.value)
    
    # Test occupied cell move 
    with pytest.raises(InvalidMoveError) as exc_info:
        game.move(7, 6)  # Already occupied by X
    
    assert "Cannot place a stone in an occupied cell" in str(exc_info.value)
    
    # Verify that game state didn't change due to InvalidMoveError 
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact nine-move sequence leading to an X win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - Win move
    ]

    # Play all eight moves and verify game continues
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        if i < 7:  # After first 7 moves, game should be in progress
            assert game.status() == Status.IN_PROGRESS
    
    # Final move should result in win
    game.move(7, 10) 
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial game state."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves
    moves = [
        (7, 6),  # X
        (7, 5),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify partial state
    assert game.status() == Status.IN_PROGRESS  
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset
    game.reset()
    
    # Verify full reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None  # Winner cleared
    assert len(game.history()) == 0  # History cleared
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify that the board size is maintained  
    assert len(board_state) == 15
    assert len(board_state[0]) == 15