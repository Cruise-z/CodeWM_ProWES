"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    assert final_game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(7, 0)
    
    # Try to make another move - should succeed
    game.move(7, 1)
    
    # Now end the game by making a winning move
    game.move(7, 2)
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)  # This should make X win
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Try to make a move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 6)
    
    # Create a new game and try to make an invalid move (out of bounds)
    new_game = CaroGame()
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)  # Out of bounds


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for Player X
    # These coordinates represent a horizontal line of 5 X's starting at row 7, col 0
    moves = [
        (7, 0),  # X move 1
        (7, 1),  # O move 1
        (7, 2),  # X move 2
        (7, 3),  # O move 2
        (7, 4),  # X move 3
        (7, 5),  # O move 3
        (7, 6),  # X move 4
        (7, 7),  # O move 4
        (7, 8),  # X move 5 - wins the game
    ]
    
    # Execute the sequence and verify no win until the 9th move
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that there's no win before the 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # On the 9th move, X should win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset behavior works correctly."""
    # Start a game and play some moves
    game = CaroGame()
    
    # Play a few moves
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.board()[7][0] == Player.X
    assert game.board()[7][1] == Player.O
    assert game.board()[7][2] == Player.X
    
    # Reset the game
    game.reset()
    
    # Verify game state after reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should revert to first player
    
    # Verify board is empty
    board_state = game.board()
    for row in range(len(board_state)):
        for col in range(len(board_state[row])):
            assert board_state[row][col] is None