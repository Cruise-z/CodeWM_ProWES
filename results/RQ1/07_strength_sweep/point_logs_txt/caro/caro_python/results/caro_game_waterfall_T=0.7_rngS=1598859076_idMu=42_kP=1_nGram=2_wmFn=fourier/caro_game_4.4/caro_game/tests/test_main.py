"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime bootstraps correctly and produces expected result."""
    # Run the demo to get the final game state
    final_game = run_demo()
    
    # Verify the game ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Check that exactly nine moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was indeed at (7, 2) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 2
    assert last_move.player == Player.X


def test_validation_precedenceGameOverError() -> None:
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to get to a winning state
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10)  # O
    game.move(7, 2)  # X - Should cause X to win
    
    # Now try to make another move after the game ended
    with pytest.raises(GameOverError):
        game.move(7, 11)  # This should raise GameOverError
        
    # Ensure the state didn't change
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_validation_precedenceInvalidMoveError_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves even when game is in progress."""
    game = CaroGame(first_player=Player.X)
    
    # Make first few moves to get going
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    
    # Try an out-of-bounds move (negative coordinate)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid move outside board
        
    # Ensure the state didn't change
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2

    
def test_validation_precedenceInvalidMoveError_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied-cell moves even when game is in progress."""
    game = CaroGame(first_player=Player.X)
    
    # Make a move first
    game.move(7, 6)  # X
    
    # Try to make a move on the same spot
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Invalid move on occupied spot
        
    # Ensure the state didn't change
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Verify canonical nine-move sequence results in X winning on the 9th move."""
    # Run the demo to get the final state
    final_game = run_demo()
    
    # Ensure the correct victory occurred
    assert final_game.status() == Status.X_WON
    
    # Check the history contains the specific sequence we expected
    expected_moves = [
        (7, 6),  # X first
        (7, 7),  # O second
        (7, 5),  # X third
        (7, 8),  # O fourth
        (7, 4),  # X fifth
        (7, 9),  # O sixth
        (7, 3),  # X seventh
        (7, 10),  # O eighth
        (7, 2),  # X ninth - should win
    ]
    actual_moves = [(move.row, move.col) for move in final_game.history()]
    
    # Check that we made the exact expected sequence in the correct order
    assert actual_moves == expected_moves
    
    # Check the last player to make a move was X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    
    # Check the winner field is properly set
    assert final_game.winner() == Player.X
    
    # Check that we're at the correct turn
    # X moved first, then O, etc., so after odd number of moves (9),
    # the current player should be X (but that doesn't apply because 
    # the game ended after the 9th move so we never get to that turn)
    # but just checking current_player won't help since it's the next player to go
    # in a running game, but since it's ended we know that current_player is 
    # the winner (though in actual gameplay we would check the last player to move)


def test_reset_behavior() -> None:
    """Verify reset brings game to clean state."""
    # Run the demo to get a fully played game
    final_game = run_demo()
    
    # Reset it
    final_game.reset()
    
    # Check the state matches initial conditions  
    assert final_game.status() == Status.IN_PROGRESS
    assert final_game.winner() is None
    assert len(final_game.history()) == 0
    assert final_game.current_player() == Player.X  # First player
    
    # Check board is fresh
    board_state = final_game.board()
    for i, row in enumerate(board_state):
        for j, cell in enumerate(row):
            # All cells should be empty now
            assert cell is None
            
            
def test_initialization_defaults() -> None:
    """Verify correct default initialization."""
    # Default size 15x15
    game = CaroGame()
    
    board_state = game.board()
    assert len(board_state) == 15
    assert all(len(row) == 15 for row in board_state)
    
    # Check that initial conditions are correct
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player