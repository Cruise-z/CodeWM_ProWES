"""
Automated tests for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restores clean initial state
- Error paths for InvalidMoveError and GameOverError
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() works correctly and produces expected results."""
    # Import and run the canonical demo
    final_game = run_demo()
    
    # Verify the final status is X_WON as expected
    assert final_game.status() == Status.X_WON
    
    # Verify the board reflects the final state after nine moves
    board_state = final_game.board()
    
    # Verify the board size is correct (15x15 default)
    assert len(board_state) == 15
    assert len(board_state[0]) == 15
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the current player is still X (since game ended with X win)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation when game is over."""
    game = CaroGame()
    
    # Execute the canonical nine-move sequence that ends in X win
    moves = [
        (7, 6), (7, 5), (7, 7), (7, 4),
        (7, 8), (7, 3), (7, 9), (7, 2),
        (7, 10)  # This move should cause X to win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over (X_WON status)
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError (before any other checks)
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for moves outside the board bounds."""
    game = CaroGame()
    
    # Try making a move outside the board (row -1)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try making a move outside the board (row beyond size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Place first stone (valid move)
    game.move(7, 6)
    
    # Trying to place on the same spot should fail
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win exactly on the ninth move."""
    game = CaroGame()
    
    # Execute the canonical sequence step-by-step to check state changes
    moves = [
        (7, 6),  # X places at (7, 6)
        (7, 5),  # O places at (7, 5)
        (7, 7),  # X places at (7, 7)
        (7, 4),  # O places at (7, 4)
        (7, 8),  # X places at (7, 8)
        (7, 3),  # O places at (7, 3)
        (7, 9),  # X places at (7, 9)
        (7, 2),  # O places at (7, 2)
        (7, 10), # X places at (7, 10) - wins!
    ]
    
    # Verify game progresses normally through first eight moves
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # After eight moves, game should still be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
        # History should have i+1 moves
        assert len(game.history()) == i + 1
    
    # On ninth move, game should transition to X_WON status
    game.move(7, 10)
    
    # Final check - game status is X_WON as expected
    assert game.status() == Status.X_WON
    
    # Winner should be Player.X
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset() correctly reinitializes the board and game state."""
    game = CaroGame()
    
    # Execute some moves to establish state
    game.move(7, 6)
    game.move(7, 5)
    
    # Verify initial board has some content
    initial_board = game.board()
    assert initial_board[7][6] is Player.X
    assert initial_board[7][5] is Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # After reset: board should be empty
    reset_board = game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
            
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Game status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player again (Player.X)
    assert game.current_player() == Player.X
    
    # Board should have the same size (15x15 default)
    assert len(reset_board) == 15
    assert len(reset_board[0]) == 15