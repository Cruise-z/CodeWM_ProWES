"""Automated tests for the Caro game implementation, verifying runtime wiring and core behaviors."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected final state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board shows a horizontal win for X at row 7
    board = final_game.board()
    # Check that the winning sequence (7,3) through (7,11) is all X
    for col in range(3, 12):
        assert board[7][col] == Player.X
    
    # Verify the winner is X
    assert final_game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the last move was X at (7, 11)
    assert history[-1].row == 7
    assert history[-1].col == 11
    assert history[-1].player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play until game ends (should be a win for X)
    game.move(7, 3)  # X
    game.move(7, 5)  # O
    game.move(7, 4)  # X
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    game.move(7, 10) # O
    game.move(7, 11) # X - wins
    
    # Verify game has ended
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError before any other checks
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even though the position is in bounds and empty, it should still raise GameOverError
    game2 = CaroGame()
    game2.move(7, 3)  # X
    game2.move(7, 5)  # O
    game2.move(7, 4)  # X
    game2.move(7, 6)  # O
    game2.move(7, 7)  # X
    game2.move(7, 8)  # O
    game2.move(7, 9)  # X
    game2.move(7, 10) # O
    game2.move(7, 11) # X - wins
    
    # Try to make a move on an empty cell that is in bounds
    with pytest.raises(GameOverError):
        game2.move(0, 0)


def test_invalid_moves_during_game():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Test occupied cell
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to place on occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first eight moves (no win)
    moves = [
        (7, 3),  # X
        (7, 5),  # O
        (7, 4),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10)  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        
        # After each move except the last, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Now make the ninth move which should result in a win
    game.move(7, 11)  # X - completes horizontal win
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the win condition by checking the board
    board = game.board()
    for col in range(3, 12):
        assert board[7][col] == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.O)
    
    # Play several moves
    game.move(7, 3)  # O
    game.move(7, 5)  # X
    game.move(7, 4)  # O
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board = game.board()
    for row in range(15):
        for col in range(15):
            assert board[row][col] is None
    
    # Verify we can make a new move after reset
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should have toggled