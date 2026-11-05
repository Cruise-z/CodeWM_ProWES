"""Automated tests for the Caro game implementation."""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the demo function
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 10
    
    # Verify board state shows a win for X
    board_state = final_game.board()
    
    # Check that the winning line is properly placed
    expected_positions = [(7, 6), (7, 7), (7, 8), (7, 9), (7, 10)]
    for row, col in expected_positions:
        assert board_state[row][col] == Player.X


def test_validation_precedence() -> None:
    """Test that validation checks happen in proper order."""
    game = CaroGame(first_player=Player.X)
    
    # First, make a valid move
    game.move(7, 7)
    
    # Now try to make another valid move as the other player
    game.move(7, 6)
    
    # Try to make a move when the game is over (should raise GameOverError)
    with pytest.raises(GameOverError):
        game.move(7, 5)
    
    # Make sure no new moves were added to history
    assert len(game.history()) == 2
    
    # Reset game to continue testing
    game.reset()
    
    # Make a move that would be invalid due to out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Row index out of bounds
    
    # Make sure no moves were added to history
    assert len(game.history()) == 0
    
    # Make a move that would be invalid due to occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell already occupied
    
    # Make sure only one move was added to history
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specific canonical nine-move sequence results in a horizontal win."""
    # Set up a new game
    game = CaroGame(first_player=Player.X)
    
    # Make eight moves that don't cause a win
    moves = [
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X
        (6, 7),  # O
        (7, 8),  # X
        (6, 8),  # O
        (7, 9),  # X
        (6, 9),  # O
    ]
    
    # Play the first eight moves
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is still in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 8
    
    # Now play the ninth move that should result in a win
    game.move(7, 10)  # X wins
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Final move in history should be (7, 10) by X
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 10
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset properly restores initial game state."""
    # Set up and play a game to completion
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    # Play the sequence to get a win
    for row, col in moves:
        game.move(row, col)
    
    # Verify game ended with win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Verify game is reset to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make a new move after reset
    game.move(7, 7)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    
    # Make sure reset doesn't change first player preference
    new_game = CaroGame(first_player=Player.O)
    new_game.reset()
    assert new_game.current_player() == Player.O