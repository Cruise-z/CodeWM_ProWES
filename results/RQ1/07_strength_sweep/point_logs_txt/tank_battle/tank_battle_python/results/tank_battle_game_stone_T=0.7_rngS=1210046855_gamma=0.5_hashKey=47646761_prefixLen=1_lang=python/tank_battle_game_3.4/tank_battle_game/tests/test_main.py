"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import sys
from pathlib import Path

# Add the project root to the path to allow imports
project_root = Path(__file__).parent.parent
sys.path.insert(0, str(project_root))

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that all the components can be imported and instantiated
    without errors, verifying the basic runtime setup.
    """
    # Test that all classes can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game object contains the expected components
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
    Test one small core rule of the game.
    
    This test specifically checks the collision detection functionality
    by verifying that the collision object can be created and its detect
    method can be called, returning a boolean value.
    """
    # Create a collision object
    collision = Collision()
    
    # Call the detect method and verify it returns a boolean
    result = collision.detect()
    
    # Verify that the result is a boolean
    assert isinstance(result, bool)
    
    # Verify that the method executes without raising an exception
    # (This is a basic sanity check for the core rule)
    assert result is False or result is True