"""Automated tests for the Caro game runtime and core rules."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected final state."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the final board shows the winning position
    board = final_game.board()
    assert board[0][0] == Player.X
    assert board[0][1] == Player.X
    assert board[0][2] == Player.X
    assert board[0][3] == Player.X
    assert board[0][4] == Player.X
    
    # Ensure no other cells in the first row are filled
    for col in range(5, 15):
        assert board[0][col] is None


def test_validation_precedence():
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame()
    
    # Play until game ends
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError before any other validation
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Try to make a move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Play a valid move
    game.move(0, 0)  # X plays at (0, 0)
    
    # Try to play on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_win():
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame()
    
    # Play first 8 moves - no win
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        
        # Game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the ninth move which should win for X
    game.move(0, 4)  # X wins!
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Final history should contain 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    game = CaroGame(first_player=Player.O)
    
    # Play some moves
    moves = [
        (0, 0),  # O
        (1, 0),  # X
        (0, 1),  # O
        (1, 1),  # X
        (0, 2),  # O - makes it 3 in a row horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Check current state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Reset the game
    game.reset()
    
    # Check that reset worked correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should revert to first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board = game.board()
    for row in range(len(board)):
        for col in range(len(board[row])):
            assert board[row][col] is None