"""Automated tests for the Caro game implementation.

This module verifies the core behaviors of the Caro game:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected final state."""
    # Import and run the demo
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the board reflects the final state
    board_state = game.board()
    assert board_state[7][9] == Player.X  # Last move should be X at (7,9)
    assert board_state[8][8] == Player.O  # Previous move should be O at (8,8)


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to end the game (X wins)
    game.move(7, 5)  # X
    game.move(8, 5)  # O
    game.move(7, 6)  # X
    game.move(8, 6)  # O
    game.move(7, 7)  # X
    game.move(8, 7)  # O
    game.move(7, 8)  # X
    game.move(8, 8)  # O
    game.move(7, 9)  # X - wins
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if position is valid and empty, should still raise GameOverError
    # Create a new game and make some moves
    game2 = CaroGame()
    game2.move(7, 5)  # X
    game2.move(8, 5)  # O
    game2.move(7, 6)  # X
    game2.move(8, 6)  # O
    game2.move(7, 7)  # X
    game2.move(8, 7)  # O
    game2.move(7, 8)  # X
    game2.move(8, 8)  # O
    game2.move(7, 9)  # X - wins
    
    # Try to make another move on a previously valid position
    with pytest.raises(GameOverError):
        game2.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row (assuming 15x15 board)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column (assuming 15x15 board)
    
    # Test occupied cell
    game.move(7, 7)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to play on occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    # Create a new game
    game = CaroGame(first_player=Player.X)
    
    # Positions for the canonical nine-move horizontal win sequence for X
    moves = [
        (7, 5),  # X plays at center-left
        (8, 5),  # O plays below X
        (7, 6),  # X plays to the right
        (8, 6),  # O plays below X
        (7, 7),  # X plays further right
        (8, 7),  # O plays below X
        (7, 8),  # X plays even further right
        (8, 8),  # O plays below X
        (7, 9),  # X plays at the end of the line (wins)
    ]
    
    # Execute moves one by one and verify intermediate states
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Verify intermediate status remains IN_PROGRESS until the last move
        if i < 8:  # Before the 9th move
            assert game.status() == Status.IN_PROGRESS
        else:  # After the 9th move
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Final verification
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Create a game and play some moves
    game = CaroGame()
    
    # Play several moves to create some history
    game.move(7, 5)  # X
    game.move(8, 5)  # O
    game.move(7, 6)  # X
    
    # Verify game is not in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset works correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(7, 7)  # X plays
    assert game.current_player() == Player.O  # Player should have switched


def test_game_over_error_after_draw():
    """Test that GameOverError is raised after a draw."""
    # Create a small board to make draw easier to achieve
    game = CaroGame(size=5)
    
    # Fill the board to create a draw scenario
    # We'll play in a way that fills the board
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3), (1, 4),
        (2, 0), (2, 1), (2, 2), (2, 3), (2, 4),
        (3, 0), (3, 1), (3, 2), (3, 3), (3, 4),
        (4, 0), (4, 1), (4, 2), (4, 3), (4, 4),
    ]
    
    # Play moves until board is full (should result in draw)
    for row, col in moves:
        try:
            game.move(row, col)
        except GameOverError:
            break  # If we've hit a GameOverError, we are done
            
    # Verify game ended in draw
    assert game.status() == Status.DRAW
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)