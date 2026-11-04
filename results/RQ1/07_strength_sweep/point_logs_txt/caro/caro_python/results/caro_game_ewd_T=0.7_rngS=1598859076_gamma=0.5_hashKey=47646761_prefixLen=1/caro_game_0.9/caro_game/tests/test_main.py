"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly enforced."""
    game = CaroGame(first_player=Player.X)
    
    # Make a valid move
    game.move(7, 3)
    
    # Attempt move when game is already over (should raise GameOverError)
    # First, we need to trigger a win condition to make the game end
    game.move(7, 4)  # O move
    game.move(7, 5)  # X move
    game.move(7, 6)  # O move
    game.move(7, 7)  # X move
    game.move(7, 8)  # O move
    game.move(7, 9)  # X move
    game.move(7, 10)  # O move
    game.move(7, 11)  # X move - win
    
    # Now attempt another move, which should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)
    
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Try making an invalid move (occupied cell)
    game.move(7, 3)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)  # Same cell, now occupied
    
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 1
    
    # Reset again
    game.reset()
    
    # Try making an invalid move (out of bounds)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that results in a horizontal win for X on the 9th move
    moves = [
        (7, 3),  # X move
        (7, 4),  # O move
        (7, 5),  # X move
        (7, 6),  # O move
        (7, 7),  # X move
        (7, 8),  # O move
        (7, 9),  # X move
        (7, 10), # O move
        (7, 11), # X move - creates a horizontal line of 5 stones
    ]
    
    # Execute first 8 moves, checking that no win occurs
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Execute the 9th move that should create a win for X
    game.move(7, 11)
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the winning move
    winning_move = game.history()[-1]
    assert winning_move.player == Player.X
    assert winning_move.row == 7
    assert winning_move.col == 11


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the game state
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    
    # Verify game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify reset works correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(7, 3)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    
    # Reset again to test reset after a win
    game.reset()
    
    # Verify we can still make moves after reset
    game.move(7, 4)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    

def test_first_player_restored_on_reset() -> None:
    """Test that the first player is properly restored on reset."""
    # Start with O as first player
    game = CaroGame(first_player=Player.O)
    
    # Make a few moves
    game.move(7, 3)  # O move (first player)
    game.move(7, 4)  # X move (second player)
    
    # Verify current player is X
    assert game.current_player() == Player.X
    
    # Reset the game
    game.reset()
    
    # Verify that first player is restored to O
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0