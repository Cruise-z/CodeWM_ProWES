"""
Automated tests for the Caro game main module and core functionalities.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_demo():
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board has the expected moves
    board_snapshot = final_game.board()
    
    # Expected moves from the canonical sequence
    expected_moves = [
        (7, 6, Player.X), (6, 6, Player.O), (7, 7, Player.X), (6, 7, Player.O),
        (7, 8, Player.X), (6, 8, Player.O), (7, 9, Player.X), (6, 9, Player.O),
        (7, 5, Player.X)
    ]
    
    # Verify each move in history matches expected positions and players
    for i, (row, col, player) in enumerate(expected_moves):
        move = final_game.history()[i]
        assert move.row == row
        assert move.col == col
        assert move.player == player
        
        # Also verify the board reflects the move
        assert board_snapshot[row][col] == player


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First, win the game to reach terminal state
    moves_to_win = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 5)
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # At this point, game status should be X_WON
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if move is in bounds and empty, it shouldn't be allowed
    game.reset()  # Reset to initial state
    
    # Fill the board to create a draw state
    draws = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3), (1, 4),
        (2, 0), (2, 1), (2, 2), (2, 3), (2, 4),
        (3, 0), (3, 1), (3, 2), (3, 3), (3, 4),
        (4, 0), (4, 1), (4, 2), (4, 3), (4, 4),
    ]
    
    for row, col in draws:
        game.move(row, col)
    
    # Board should be full now
    assert game.board()[0][0] is not None  # At least one move made
    
    # Game should be in DRAW state
    assert game.status() == Status.DRAW
    
    # Trying again should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Row less than 0
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Column less than 0
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row exceeds board size
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column exceeds board size
    
    # Make a legal move to populate the board
    game.move(7, 6)  # This should work
    assert game.current_player() == Player.O  # Current player should be O next
    
    # Try to place on an already occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Position already occupied

    # Verify game state remains unchanged
    assert game.board()[7][6] == Player.X
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame()
    
    # Sequence leading to a horizontal win for X
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 5)
    ]
    
    # After 1 to 7 moves, game should still be IN_PROGRESS
    for i, (row, col) in enumerate(moves[:7]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # After 8th move, still no win
    game.move(moves[7][0], moves[7][1])
    assert game.status() == Status.IN_PROGRESS
    
    # After 9th move, X should have a horizontal win (positions 5,6,7,8,9 in row 7)
    game.move(moves[8][0], moves[8][1])
    
    # Verify the win condition was triggered
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Perform some moves to establish state
    moves = [
        (0, 0), (0, 1), (1, 0), (1, 1),
        (2, 0)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    assert game.board()[0][0] == Player.X
    assert game.board()[0][1] == Player.O
    assert game.current_player() == Player.X  # Next player after last move is X
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should revert to initial first player
    
    # Board should be completely empty
    board_snapshot = game.board()
    for row in range(game._board.size):
        for col in range(game._board.size):
            assert board_snapshot[row][col] is None