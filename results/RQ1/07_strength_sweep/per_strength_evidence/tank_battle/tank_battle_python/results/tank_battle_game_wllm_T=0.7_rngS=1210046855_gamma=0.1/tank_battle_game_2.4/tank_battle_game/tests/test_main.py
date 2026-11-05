"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
from unittest.mock import patch

# Import the modules that are part of the core domain logic
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the runtime entry point can be imported and executed without errors.
    
    This test ensures that the basic runtime wiring works correctly,
    verifying that all modules can be imported and the main entry point
    can be called without exceptions.
    """
    # Test that we can import all the required modules
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that we can instantiate the Game class
    game = Game()
    assert game is not None
    
    # Test that the Game instance has the expected attributes
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that the attributes are of the correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule():
    """
    Test one small core rule of the game.
    
    This test verifies that the core logic of the game works as expected
    by testing the basic functionality of the tank firing mechanism.
    """
    # Create a tank instance
    tank = Tank()
    
    # Verify that the tank can be instantiated
    assert tank is not None
    
    # Mock the print function to capture output
    with patch('sys.stdout') as mock_stdout:
        # Call the fire method
        tank.fire()
        
        # Verify that the fire method was called
        # Note: We're not asserting the exact output since that's implementation detail
        # but we verify the method executes without error
        assert mock_stdout.write.called or mock_stdout.flush.called


def test_game_run_method():
    """
    Test that the game run method executes without errors.
    
    This test verifies that the main game orchestration works correctly
    by running the game's run method which should coordinate all components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that the game can be instantiated
    assert game is not None
    
    # Mock the print functions to capture output
    with patch('builtins.print') as mock_print:
        # Call the run method
        game.run()
        
        # Verify that print was called at least once (indicating execution)
        # We don't verify exact output since that's implementation detail
        # but we ensure no exceptions occurred during execution
        assert mock_print.called


def test_collision_detection_returns_boolean():
    """
    Test that collision detection returns a boolean value.
    
    This validates one small core rule: collision detection should return a boolean.
    """
    # Create a collision instance
    collision = Collision()
    
    # Verify that the collision detector can be instantiated
    assert collision is not None
    
    # Call the detect method
    result = collision.detect()
    
    # Verify that the result is a boolean
    assert isinstance(result, bool)


def test_state_update_modifies_score():
    """
    Test that the state update method modifies the score.
    
    This validates another core rule: the game state should update properly.
    """
    # Create a state instance
    state = State()
    
    # Verify that the state manager can be instantiated
    assert state is not None
    
    # Store initial score
    initial_score = state._score
    
    # Call the update method
    state.update()
    
    # Verify that the score was incremented (since game_over is False by default)
    assert state._score == initial_score + 10