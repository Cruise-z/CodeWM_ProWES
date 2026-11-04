"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime wiring works correctly."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has the expected history length
    assert len(final_game.history()) == 9
    
    # Verify the current player is still X (since game ended)
    assert final_game.current_player() == Player.X
    
    # Verify the winner is X
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that validation precedence is maintained correctly."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(7, 7)
    
    # Try to make another move when the game is still in progress - should work
    game.move(7, 8)
    
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Now, try to play after game has ended (should raise GameOverError)
    # Complete a win condition
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)
    game.move(7, 12)
    
    # At this point the game should be won by X (but we'll make one more move)
    # Actually, let's reinitialize a game to test GameOverError properly
    game_over = CaroGame()
    game_over.move(7, 7)  # X makes a move
    game_over.move(6, 6)  # O makes a move  
    game_over.move(7, 8)  # X makes a move
    game_over.move(6, 7)  # O makes a move
    game_over.move(7, 9)  # X makes a move 
    game_over.move(6, 8)  # O makes a move
    game_over.move(7, 10)  # X makes a move
    game_over.move(6, 9)  # O makes a move
    game_over.move(7, 11)  # X makes a winning move
    
    # Game should be won by X now
    assert game_over.status() == Status.X_WON
    
    # Trying to make a move now should raise GameOverError
    with pytest.raises(GameOverError):
        game_over.move(7, 12)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves."""
    game = CaroGame()
    
    # Test out-of-bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Assuming 15x15 board
        
    # Test occupied cell raises InvalidMoveError
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to occupy already filled cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact canonical sequence
    moves = [
        (7, 3), (6, 3), (7, 4), (6, 4),
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7)
    ]
    
    # Make first eight moves, verify no win yet
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Game should be in progress at each step
        assert game.status() == Status.IN_PROGRESS
        # History should have i+1 moves
        assert len(game.history()) == i + 1
    
    # Make the ninth move that should cause X to win
    game.move(7, 7)
    
    # Final status should be X_WON
    assert game.status() == Status.X_WON
    
    # Winner should be X
    assert game.winner() == Player.X
    
    # History should have 9 moves
    assert len(game.history()) == 9
    
    # Last move in history should be the winning move
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 7
    assert last_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 7)
    game.move(6, 6)
    
    # Verify game has moved forward
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # After reset, game should be pristine
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player
    assert game.winner() is None
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # The board should be the same size as initially (15x15)
    assert len(board_state) == 15
    assert len(board_state[0]) == 15
    
    # Resetting again should still work
    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None