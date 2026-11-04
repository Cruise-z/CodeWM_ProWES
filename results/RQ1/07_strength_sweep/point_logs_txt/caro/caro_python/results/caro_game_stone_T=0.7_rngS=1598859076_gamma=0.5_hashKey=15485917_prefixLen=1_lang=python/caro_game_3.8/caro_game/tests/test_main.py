"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    final_game = run_demo()
    
    # Ensure the final game status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Check that the final move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Ensure the current player is still Player.X (since game ended)
    assert final_game.current_player() == Player.X
    
    # Ensure winner is correctly set to Player.X
    assert final_game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # First make a valid move
    game.move(7, 7)
    
    # Now make another valid move
    game.move(7, 6)
    
    # Win the game with a fifth consecutive stone
    game.move(7, 5)
    game.move(7, 4)
    game.move(7, 3)
    game.move(7, 2)
    game.move(7, 1)
    
    # At this point, game status should be X_WON
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 0)
    
    # Attempting to make another move when already won 
    # should still raise GameOverError, even if it would otherwise be valid
    with pytest.raises(GameOverError):
        game.move(6, 6)


def test_invalid_move_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS games."""
    game = CaroGame()
    
    # Try to make a move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Ensure the state did not change
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied_cell() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells in IN_PROGRESS games."""
    game = CaroGame()
    
    # First move is valid
    game.move(7, 7)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    
    # Try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Try to make a move on another occupied cell  
    game.move(7, 6)
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)
        
    # Ensure the state did not change unexpectedly
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Exact sequence that leads to a horizontal X win on the ninth move
    moves = [
        (7, 4),  # X
        (7, 3),  # O
        (7, 5),  # X
        (7, 2),  # O
        (7, 6),  # X
        (7, 1),  # O
        (7, 7),  # X
        (7, 0),  # O
        (7, 8),  # X - Should win
    ]
    
    # Play through until 8 moves
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        
        # During the first 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        
    # Now make the 9th move
    row, col = moves[8]
    game.move(row, col)
    
    # Final move should have caused X to win
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check final board state shows the winning line
    board = game.board()
    expected_row = [None] * 15
    expected_row[0] = Player.O
    expected_row[1] = Player.O
    expected_row[2] = Player.O
    expected_row[3] = Player.X
    expected_row[4] = Player.X
    expected_row[5] = Player.X
    expected_row[6] = Player.X
    expected_row[7] = Player.X
    expected_row[8] = Player.X
    expected_row[9] = None
    expected_row[10] = None
    expected_row[11] = None
    expected_row[12] = None
    expected_row[13] = None
    expected_row[14] = None
    
    assert board[7] == expected_row


def test_reset_behavior() -> None:
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform a sequence of moves
    game.move(7, 4)
    game.move(7, 3)
    game.move(7, 5)
    game.move(7, 2)
    game.move(7, 6)
    game.move(7, 1)
    game.move(7, 7)
    game.move(7, 0)
    game.move(7, 8)  # This should win
    
    # Game should be won now
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    
    # Reset the game
    game.reset()
    
    # Game state should now match initial configuration
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    
    # Check board is completely empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None