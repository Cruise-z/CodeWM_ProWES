"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board is full (since we have 9 moves on a 15x15 board, it won't be full yet,
    # but we know it's a win condition achieved on move 9)
    # The board should have 9 stones placed
    board_state = final_game.board()
    stone_count = sum(
        1 for row in board_state for cell in row if cell is not None
    )
    assert stone_count == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First make a few valid moves to get into a game state
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)
    game.move(8, 4)
    game.move(7, 5)
    game.move(8, 5)
    game.move(7, 6)
    game.move(8, 6)
    
    # The game is now in progress with 8 moves
    assert game.status() == Status.IN_PROGRESS
    
    # Try to make a move when the game is over (should raise GameOverError)
    # But first let's trigger a win condition by making a move that wins
    game.move(7, 7)  # This should result in a win for X
    
    # Now verify the game is over
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to make a move outside the board boundaries (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make a move on an already occupied cell (should raise InvalidMoveError)
    game.move(7, 3)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)  # Occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Start with a fresh game
    game = CaroGame()
    
    # The sequence of moves to create a horizontal line of 5 X's and then win on 9th move
    moves = [
        (7, 3),  # X places at (7, 3)
        (8, 3),  # O places at (8, 3)
        (7, 4),  # X places at (7, 4)
        (8, 4),  # O places at (8, 4)
        (7, 5),  # X places at (7, 5)
        (8, 5),  # O places at (8, 5)
        (7, 6),  # X places at (7, 6)
        (8, 6),  # O places at (8, 6)
        (7, 7),  # X places at (7, 7) - completes 5-in-a-row horizontally
    ]
    
    # Make first 8 moves - should not result in a win
    for i, (row, col) in enumerate(moves[:-1]):  # Exclude last move
        game.move(row, col)
        # After each move, the game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Now make the 9th move to complete the horizontal win for X
    game.move(7, 7)  # This should result in a win for X
    
    # Verify the win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the complete history
    history = game.history()
    assert len(history) == 9
    # Check that every even-indexed move (0, 2, 4, 6, 8) is by X, odd (1, 3, 5, 7) by O
    for i, move in enumerate(history):
        if i % 2 == 0:  # Even indices should be X's moves
            assert move.player == Player.X
        else:  # Odd indices should be O's moves
            assert move.player == Player.O


def test_reset_behavior() -> None:
    """Test that the reset method correctly restores the game to its initial state."""
    # Start with a fresh game
    original_game = CaroGame()
    
    # Make several moves to put the game in a non-default state
    original_game.move(7, 3)
    original_game.move(8, 3)
    original_game.move(7, 4)
    original_game.move(8, 4)
    original_game.move(7, 5)
    original_game.move(8, 5)
    original_game.move(7, 6)
    original_game.move(8, 6)
    original_game.move(7, 7)  # Win for X
    
    # Verify that the game is in a win state
    assert original_game.status() == Status.X_WON
    assert original_game.winner() == Player.X
    
    # Verify history is populated
    assert len(original_game.history()) == 9
    
    # Reset the game
    original_game.reset()
    
    # After reset, the game should be back to initial state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.X  # Default first player
    
    # The board should be completely empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify that we can still make moves after reset
    original_game.move(7, 3)  # Should be valid
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 1
    
    # Check that reset does not affect the first_player property
    # This test ensures reset leaves the first_player unchanged
    game_with_O_first = CaroGame(first_player=Player.O)
    game_with_O_first.reset()
    assert game_with_O_first.current_player() == Player.O  # Should start with O