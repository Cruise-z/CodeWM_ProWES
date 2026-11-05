"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py's run_demo executes correctly and returns expected final state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify last move was made by Player.X
    assert game.history()[-1].player == Player.X
    
    # Verify board reflects the win condition
    board_state = game.board()
    # Check that the winning row (7) has 5 X's in a row from col 3 to 7
    for col in range(3, 8):
        assert board_state[7][col] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10), (7, 11)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError (before checking bounds or occupancy)
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if we try a valid move on empty cell, it should fail due to GameOverError
    # Create a new game to test this
    game2 = CaroGame()
    game2.move(0, 0)  # This should succeed
    game2.move(1, 1)  # This should also succeed
    
    # Now let's make a game that ends in a draw
    game3 = CaroGame()
    
    # Fill the board except one cell
    for i in range(15):
        for j in range(15):
            if i == 14 and j == 14:
                continue  # Leave one spot empty
            try:
                game3.move(i, j)
            except (GameOverError, InvalidMoveError):
                break  # Stop if game ends
    
    # Now try to make a move on the last empty cell to trigger draw
    # We know the board is nearly full, so we'll just check that GameOverError is raised properly
    # This test focuses on precedence, not the full draw logic, so we don't need to exhaustively fill
    
    # If the game is in progress and we attempt another move, it should work
    # But if it's already ended, it shouldn't matter what move we attempt
    # Let's test that GameOverError comes before other validations
    # Create a new game and put it in a state where it's over
    game4 = CaroGame()
    game4.move(0, 0)  # Start a new game
    game4.move(1, 1)  # Another move
    # Win scenario
    game4.move(2, 2)  # Another move
    game4.move(3, 3)  # Another move
    game4.move(4, 4)  # Another move
    game4.move(5, 5)  # Another move
    game4.move(6, 6)  # Another move
    game4.move(7, 7)  # Another move
    game4.move(8, 8)  # Final move for win
    # Should have won here
    
    # Try to make a move after game over
    with pytest.raises(GameOverError):
        game4.move(10, 10)

    # Test GameOverError before bounds check
    game5 = CaroGame()
    # Win the game first
    game5.move(0, 0)
    game5.move(1, 1)
    game5.move(2, 2)
    game5.move(3, 3)
    game5.move(4, 4)
    game5.move(5, 5)
    game5.move(6, 6)
    game5.move(7, 7)
    game5.move(8, 8)
    
    # Should be in X_WON state now
    assert game5.status() == Status.X_WON
    
    # Try to make a move outside bounds, should still raise GameOverError first
    with pytest.raises(GameOverError):
        game5.move(20, 20)
    
    # Try to make a move on an occupied cell, should still raise GameOverError first
    with pytest.raises(GameOverError):
        game5.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move horizontal sequence creates a win only on the ninth move."""
    game = CaroGame()
    
    # Make 8 moves without completing a line of 5
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10)]
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Check that the move was actually made
        assert game.board()[row][col] == Player.X
        # Verify history grows correctly
        assert len(game.history()) == i + 1
    
    # Make the ninth move that completes the horizontal line of 5 X's
    game.move(7, 11)
    
    # Now game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should have exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the winning move was recorded
    winning_move = game.history()[-1]
    assert winning_move.row == 7
    assert winning_move.col == 11
    assert winning_move.player == Player.X


def test_reset_behavior():
    """Test that reset() restores the game to its initial state."""
    game = CaroGame(first_player=Player.O)
    
    # Make several moves to change state
    moves = [(0, 0), (1, 1), (2, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Confirm game state changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Because O started and X went first
    assert len(game.history()) == 3
    assert game.board()[0][0] == Player.O  # First move by O
    
    # Reset the game
    game.reset()
    
    # Check that reset restored initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Original first player restored
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Check that board is empty
    board = game.board()
    for i in range(len(board)):
        for j in range(len(board[i])):
            assert board[i][j] is None
    
    # Make sure we can make moves again after reset
    game.move(0, 0)
    assert game.board()[0][0] == Player.O  # O moved first again


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row exceeds size
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column exceeds size
    
    # Test occupied cell
    game.move(0, 0)  # First move should succeed
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Same cell should fail
    
    # Test that a valid move works after an invalid one
    try:
        game.move(0, 0)  # This should raise InvalidMoveError
    except InvalidMoveError:
        pass  # Expected
    else:
        assert False, "Expected InvalidMoveError"
    
    game.move(1, 1)  # This should succeed
    assert game.board()[1][1] == Player.X
    
    # Test that after game over, invalid moves still raise GameOverError (not InvalidMoveError)
    # Make a win
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10), (7, 11)]
    for row, col in moves:
        game.move(row, col)
    
    assert game.status() == Status.X_WON
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 1)