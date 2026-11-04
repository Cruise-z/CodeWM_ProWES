"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game through
protocol-level testing of the runtime wiring, core rules, and error handling.
"""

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
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board = final_game.board()
    assert board[7][3] == Player.X
    assert board[7][4] == Player.O
    assert board[7][5] == Player.X
    assert board[7][6] == Player.O
    assert board[7][7] == Player.X
    assert board[7][8] == Player.O
    assert board[7][9] == Player.X
    assert board[7][10] == Player.O
    assert board[7][11] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play moves until game ends
    moves = [
        (7, 3),  # X: First stone
        (7, 4),  # O: Block attempt
        (7, 5),  # X: Second stone
        (7, 6),  # O: Block attempt  
        (7, 7),  # X: Third stone
        (7, 8),  # O: Block attempt
        (7, 9),  # X: Fourth stone
        (7, 10), # O: Block attempt
        (7, 11), # X: Fifth stone - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Test that GameOverError takes precedence over bounds checking
    # even when out of bounds
    with pytest.raises(GameOverError):
        game.move(20, 20)
    
    # Test that GameOverError takes precedence over occupied cell check
    # even when cell would be occupied
    with pytest.raises(GameOverError):
        game.move(7, 3)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play first eight moves - no win
    moves = [
        (7, 3),  # X: First stone
        (7, 4),  # O: Block attempt
        (7, 5),  # X: Second stone
        (7, 6),  # O: Block attempt  
        (7, 7),  # X: Third stone
        (7, 8),  # O: Block attempt
        (7, 9),  # X: Fourth stone
        (7, 10), # O: Block attempt
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # X's turn
    
    # Play ninth move - should result in win for X
    game.move(7, 11)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should have 9 moves
    assert len(game.history()) == 9
    
    # Last move should be at (7, 11) by Player.X
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 11
    assert last_move.player == Player.X
    

def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame()
    
    # Play some moves
    moves = [
        (7, 3),  # X: First stone
        (7, 4),  # O: Block attempt
        (7, 5),  # X: Second stone
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should revert to first player
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify we can make a move after reset
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.history()[0].player == Player.X


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(0, 0)  # Valid move
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to same occupied cell
    
    # Test that invalid moves don't change state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Should be O's turn now


def test_board_initialization() -> None:
    """Test that board is properly initialized with correct dimensions."""
    game = CaroGame()
    
    # Default board should be 15x15
    board = game.board()
    assert len(board) == 15
    assert len(board[0]) == 15
    
    # Create a smaller board
    small_game = CaroGame(size=5)
    small_board = small_game.board()
    assert len(small_board) == 5
    assert len(small_board[0]) == 5


def test_first_player_setting() -> None:
    """Test that first player setting works correctly."""
    # Test with O as first player
    game_o = CaroGame(first_player=Player.O)
    assert game_o.current_player() == Player.O
    
    # Play a move
    game_o.move(0, 0)
    assert game_o.current_player() == Player.X  # Should switch to X
    
    # Test with X as first player (default)
    game_x = CaroGame(first_player=Player.X)
    assert game_x.current_player() == Player.X
    
    # Play a move
    game_x.move(0, 1)
    assert game_x.current_player() == Player.O  # Should switch to O