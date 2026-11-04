"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine through
headless, deterministic tests that cover runtime wiring, validation precedence,
canonical win conditions, reset behavior, and error paths.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board shows the expected configuration
    board_state = final_game.board()
    # Check that the winning row (row 7) has the expected pattern
    # X at (7, 9) should be the last move that caused the win
    assert board_state[7][9] == Player.X
    # Check that the previous positions are filled appropriately
    assert board_state[7][5] == Player.O
    assert board_state[7][6] == Player.O
    assert board_state[7][7] == Player.O
    assert board_state[7][8] == Player.O
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play until it ends (win)
    game = CaroGame(first_player=Player.X)
    
    # Play moves until X wins horizontally
    moves = [
        (7, 5), (8, 5),  # O's first two moves
        (7, 6), (8, 6),  # O's next two moves
        (7, 7), (8, 7),  # O's next two moves
        (7, 8), (8, 8),  # O's next two moves
        (7, 9),          # X's ninth move - wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now won by X
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell
    # Make first move to occupy (0, 0)
    game.move(0, 0)
    
    # Try to make another move at same position
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Verify game state hasn't changed
    assert game.current_player() == Player.O  # Should be O's turn
    assert game.status() == Status.IN_PROGRESS  # Game should still be in progress


def test_canonical_nine_move_win() -> None:
    """Test that the canonical nine-move sequence results in a horizontal win for X."""
    # Create game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Define the exact moves from the canonical sequence
    moves = [
        (7, 5), (8, 5),  # O's first two moves
        (7, 6), (8, 6),  # O's next two moves
        (7, 7), (8, 7),  # O's next two moves
        (7, 8), (8, 8),  # O's next two moves
        (7, 9),          # X's ninth move - wins horizontally
    ]
    
    # Play each move separately and verify state changes
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # For first 8 moves, game should be in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        
        # On the 9th move, X should win
        if i == 8:
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Verify final board state matches expectations
    board = game.board()
    
    # Check X's winning move
    assert board[7][9] == Player.X
    
    # Check O's moves
    assert board[8][5] == Player.O
    assert board[8][6] == Player.O
    assert board[8][7] == Player.O
    assert board[8][8] == Player.O
    
    # Check X's intermediate moves
    assert board[7][5] == Player.O
    assert board[7][6] == Player.O
    assert board[7][7] == Player.O
    assert board[7][8] == Player.O


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Create game and play some moves to change its state
    game = CaroGame(first_player=Player.X)
    
    # Play several moves
    game.move(0, 0)
    game.move(1, 1)
    game.move(2, 2)
    
    # Verify game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify game is now in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify we can play a new move
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 1