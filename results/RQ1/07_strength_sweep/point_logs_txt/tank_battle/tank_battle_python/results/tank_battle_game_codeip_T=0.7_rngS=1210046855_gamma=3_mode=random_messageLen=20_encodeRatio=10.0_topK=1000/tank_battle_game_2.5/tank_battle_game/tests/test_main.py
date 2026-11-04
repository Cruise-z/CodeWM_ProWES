"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the task requirements.
"""

import sys
import os

# Add the project root to the path so we can import the modules
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game components can be imported and instantiated correctly.
    
    This test ensures that all the core modules can be imported and that
    the main Game class can be instantiated without errors.
    """
    # Test that all required classes can be imported and instantiated
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Test that Game can be instantiated
    game = Game()
    
    # Verify that the game components are properly stored as private attributes
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that the components are of the correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule():
    """
    Test one small core rule: collision detection returns a boolean value.
    
    This test verifies that the collision detection logic returns the expected type
    even if the actual implementation is stubbed.
    """
    # Create a collision instance
    collision = Collision()
    
    # Call the detect method and verify it returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)
    
    # Since our implementation currently always returns False,
    # we verify that this is the case
    assert result is False


def test_game_run_method_exists():
    """
    Test that the Game class has a run method and that it can be called.
    
    This ensures the main game loop entry point exists and is callable.
    """
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))
    
    # Verify that calling run doesn't raise an exception
    try:
        game.run()
        # If we get here without exception, the test passes
        assert True
    except Exception as e:
        # If an exception was raised, fail the test
        assert False, f"Game.run() raised an exception: {e}"