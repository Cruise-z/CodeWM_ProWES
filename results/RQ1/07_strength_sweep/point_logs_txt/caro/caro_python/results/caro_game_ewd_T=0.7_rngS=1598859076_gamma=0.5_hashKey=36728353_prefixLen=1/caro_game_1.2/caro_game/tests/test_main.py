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


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board shows a horizontal line of 5 X's
    board_state = final_game.board()
    expected_row = 7
    # Check that positions 0-4 in row 7 are X
    for col in range(5):
        assert board_state[expected_row][col] == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 0


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win condition for X
    moves_to_win = [
        (7, 4),  # X
        (7, 5),  # O
        (7, 3),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 1),  # X
        (7, 8),  # O
        (7, 0),  # X - completes 5-in-a-row horizontally
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if coordinates are valid, it should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 1)
    
    # Test that invalid moves during IN_PROGRESS don't cause issues
    # Create a new game to test this scenario
    game2 = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game2.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game2.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game2.move(0, 15)
    
    # Test occupied cell raises InvalidMoveError
    game2.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game2.move(0, 0)  # Trying to move to occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence leads to an X win on the ninth move."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # Positions that create a horizontal win for X
    moves = [
        (7, 4),  # X - 1st move
        (7, 5),  # O - 2nd move
        (7, 3),  # X - 3rd move
        (7, 6),  # O - 4th move
        (7, 2),  # X - 5th move
        (7, 7),  # O - 6th move
        (7, 1),  # X - 7th move
        (7, 8),  # O - 8th move
        (7, 0),  # X - 9th move, creates 5-in-a-row
    ]
    
    # Track game state after each move
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Verify no win after first 8 moves
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        
        # Verify win occurs on 9th move
        if i == 8:
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the board to clean initial state."""
    # Create and play a game
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [(0, 0), (0, 1), (1, 0), (1, 1)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify that we're in progress and have history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    
    # Reset the game
    game.reset()
    
    # Verify that the board is clear
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify that the history is cleared
    assert len(game.history()) == 0
    
    # Verify that the status is back to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify that the current player is back to first player
    assert game.current_player() == Player.X
    
    # Verify that the winner is None
    assert game.winner() is None