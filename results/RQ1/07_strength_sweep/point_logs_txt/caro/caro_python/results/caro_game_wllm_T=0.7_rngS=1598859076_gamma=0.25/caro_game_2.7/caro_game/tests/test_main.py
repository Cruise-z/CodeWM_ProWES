"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2


def test_validation_precedence():
    """Test that validation precedence is correctly implemented:
    1. GameOverError is raised before any other validations when game is over
    2. InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games
    """
    # Create a new game
    game = CaroGame()
    
    # Make moves to reach a winning state for X
    moves = [(7, 6), (7, 7), (7, 5), (7, 8), (7, 4), (7, 9), (7, 3), (7, 10), (7, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Reset the game to IN_PROGRESS state
    game.reset()
    
    # Make a few moves to get to a state where it's O's turn
    game.move(0, 0)  # X
    game.move(0, 1)  # O
    
    # Now test InvalidMoveError conditions
    
    # Test out-of-bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col
    
    # Test occupied cell move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence:
    - No win before ninth move
    - Immediate win on ninth move
    """
    # Create a new game
    game = CaroGame()
    
    # Make first 8 moves, should not result in a win
    moves = [(7, 6), (7, 7), (7, 5), (7, 8), (7, 4), (7, 9), (7, 3), (7, 10)]
    for row, col in moves:
        game.move(row, col)
        # Game should remain in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move, should result in a win
    game.move(7, 2)  # This should cause X to win horizontally
    assert game.status() == Status.X_WON
    
    # Check that the history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Check that the winning move was recorded correctly
    winning_move = game.history()[-1]
    assert winning_move.player == Player.X
    assert winning_move.row == 7
    assert winning_move.col == 2


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Create and manipulate a game
    game = CaroGame()
    
    # Make several moves
    moves = [(0, 0), (0, 1), (1, 0), (1, 1)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 4
    
    # Reset the game
    game.reset()
    
    # Verify reset restores initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that the board is the correct size
    assert len(board_state) == 15
    assert len(board_state[0]) == 15