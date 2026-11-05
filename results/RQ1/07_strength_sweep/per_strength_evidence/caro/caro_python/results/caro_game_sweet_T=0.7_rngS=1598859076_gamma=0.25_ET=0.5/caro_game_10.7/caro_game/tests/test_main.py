"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 8


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations if game is over."""
    # Create a game and trigger a win
    game = CaroGame()
    # Make moves to create a winning configuration for X
    winning_moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4)]
    for row, col in winning_moves:
        game.move(row, col)
    
    # At this point, game should be in X_WON状态
    assert game.status() == Status.X_WON
    
    # Now test that trying to make another move raises GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 5


def test_invalid_move_errors():
    """Test that InvalidMoveError is correctly raised for out-of-bounds and occupied cell."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test another out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Make a valid move to occupy a cell
    game.move(0, 0)
    
    # Now try to make another move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Game state should remain unchanged after invalid moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1

    # Game is in progress - no errors when making other valid moves
    game.move(0, 1)
    assert len(game.history()) == 2


def test_canonical_nine_move_horizontal_win():
    """Test behavior of exactly the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make seven moves, expecting no wins until the ninth
    horizontal_win_moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - winning move
    ]
    
    # Check that no wins happen through step 8
    for i, (row, col) in enumerate(horizontal_win_moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS, f"Status changed unexpectedly after move {i}"
     
    # Make the actual winning move - ninth move, should result in X WIN  
    game.move(7, 8)
  
    # Check that the game state has ended and that X was the winner
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset method properly resets to initial conditions."""
    # Setup the game state like we did in the demo
    game = CaroGame()
    horizontal_win_moves = [
        (7, 0),   # X
        (7, 1),   # O
        (7, 2),   # X
        (7, 3),   # O
        (7, 4),   # X
        (7, 5),   # O
        (7, 6),   # X
        (7, 7),   # O
        (7, 8),   # X - winning move
    ]
    
    expected_history_items = []
    for row, col in horizontal_win_moves:
        game.move(row, col)
        expected_history_items.append((row, col))


    # Reset the game 
    game.reset()
    
    # Check that board is clean
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None, "Board should be empty after reset"
    
    # Check that history is reset
    assert len(game.history()) == 0
    
    # Check that the game state is reset correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X # X as start player

    
    # Check that the board is reset with same properties   
    expected_size = 15
    assert game.board_size() == expected_size, "Board size should remain consistent"

    # Make one legal move to make sure everything functions again
    game.move(0, 0)
    assert len(game.history()) == 1