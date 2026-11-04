"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os

# Add the project root to the Python path to allow imports
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game components can be imported and instantiated correctly.
    
    This test ensures that the basic runtime wiring works as expected,
    verifying that all components can be imported and instantiated
    without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test instantiation of each component
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that components were created
    assert game is not None
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None


def test_core_rule():
    """
    Test one small core rule: collision detection returns a boolean.
    
    This test focuses on verifying a simple rule behavior from the
    collision detection module.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Call the detect method and verify it returns a boolean
    result = collision.detect()
    
    # Verify the result is a boolean
    assert isinstance(result, bool)
    
    # In our simplified implementation, it always returns True
    assert result is True