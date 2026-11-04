"""Test cases for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was at (7, 4) by Player X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validation checks."""
    # Start a game and play until win/draw
    game = CaroGame()
    
    # Play moves to get to a win condition
    moves = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)]
    for row, col in moves:
        game.move(row, col)
        
    # Now try to make a move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Try to make a move outside board bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make a move on an occupied cell - should raise InvalidMoveError
    # Make first move to occupy (7, 0)
    game.move(7, 0)
    
    # Try to make another move at same position - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)
        
    # Verify game state remains unchanged after invalid moves
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specific nine-move sequence to create a horizontal win for Player X."""
    # Initialize a fresh game
    game = CaroGame()
    
    # The sequence from the original implementation
    moves = [
        (7, 0),  # X move
        (6, 0),  # O move
        (7, 1),  # X move
        (6, 1),  # O move
        (7, 2),  # X move
        (6, 2),  # O move
        (7, 3),  # X move
        (6, 3),  # O move
        (7, 4),  # X move - this creates a win for X 
    ]
    
    # Check each move in sequence and verify game state
    for i, (row, col) in enumerate(moves):
        # Before each move, verify game is still in progress except last move
        if i < len(moves) - 1:
            assert game.status() == Status.IN_PROGRESS
        elif i == len(moves) - 1:
            # Last move should result in a win for X
            assert game.status() == Status.X_WON
        
        # Execute the move
        game.move(row, col)
        
        # Check that we have correct history length
        assert len(game.history()) == i + 1
        
        # Check that the most recent move is correct
        last_move = game.history()[-1]
        assert last_move.row == row
        assert last_move.col == col
        assert last_move.player == (Player.X if i % 2 == 0 else Player.O)
        
    # Final verification that we indeed have a win for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Check final board state - should have X at positions (7, 0) through (7, 4)
    board_state = game.board()
    for col in range(5):
        assert board_state[7][col] == Player.X
    # Check that other positions are still empty or occupied by O
    for col in range(5, 15):
        assert board_state[7][col] is None or board_state[7][col] == Player.O


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial clean state."""
    # Start a game and play some moves to make it non-empty
    game = CaroGame()
    game.move(7, 0)  # X move
    game.move(6, 0)  # O move
    game.move(7, 1)  # X move
    
    # Verify game is no longer in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    # Board should have some content now
    board_state = game.board()
    assert board_state[7][0] == Player.X
    assert board_state[6][0] == Player.O
    assert board_state[7][1] == Player.X
    
    # Now reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    # Board should be completely empty again
    board_state = game.board()
    for i in range(game._board.size):
        for j in range(game._board.size):
            assert board_state[i][j] is None
    
    # Start another sequence to make sure reset works for multiple cycles
    game.move(5, 5)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Next move should be O