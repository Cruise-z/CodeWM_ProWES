"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Import and run the demo function
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board has the expected moves
    board = final_game.board()
    # Check that the winning move (7, 8) is occupied by Player.X
    assert board[7][8] == Player.X
    # Check that the previous moves are also present
    assert board[7][0] == Player.X
    assert board[7][1] == Player.O
    assert board[7][2] == Player.X
    assert board[7][3] == Player.O
    assert board[7][4] == Player.X
    assert board[7][5] == Player.O
    assert board[7][6] == Player.X
    assert board[7][7] == Player.O
    
    # Verify the history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the current player is still X (should not have changed after win)
    assert final_game.current_player() == Player.X
    
    # Verify the winner is X
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that validation precedence is respected: GameOverError before other checks."""
    game = CaroGame()
    
    # Make a few moves to get to a winning state
    game.move(0, 0)  # X
    game.move(1, 0)  # O  
    game.move(0, 1)  # X
    game.move(1, 1)  # O
    game.move(0, 2)  # X
    game.move(1, 2)  # O
    game.move(0, 3)  # X
    game.move(1, 3)  # O
    game.move(0, 4)  # X - this should result in a win for X
    
    # At this point, game should be won by X
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Even though we're making a valid move, it shouldn't matter since the game is over
    game = CaroGame()
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(1, 1)  # O
    game.move(0, 2)  # X
    game.move(1, 2)  # O
    game.move(0, 3)  # X
    game.move(1, 3)  # O
    game.move(0, 4)  # X - win
    
    # Now the game is won, trying to play in bounds but occupied should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)  # occupied cell, but game is already over


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bound and occupied cell moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row beyond size limit
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column beyond size limit
    
    # Test occupied cell moves
    game.move(0, 0)  # X makes first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in an X win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact sequence described in the canonical moves
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - should win
    ]
    
    # Simulate first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Execute the final move that should result in a win for X
    game.move(7, 8)
    
    # Verify the game state after the final win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert game.current_player() == Player.X  # Should remain X since we've already won
    
    # Verify history length
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset properly clears the board and resets game state."""
    game = CaroGame()
    
    # Make some moves
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    game.move(2, 2)  # X
    
    # Verify game isn't in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Next player after X
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Reset should restore first player
    
    # Verify we can move again
    game.move(0, 0)
    assert game.board()[0][0] == Player.X