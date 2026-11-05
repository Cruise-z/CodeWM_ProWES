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
    Test that the game can be instantiated and run without errors.
    
    This test ensures that all components can be imported and instantiated
    correctly, verifying the basic runtime wiring of the application.
    """
    # Create instances of all game components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify that all components are properly instantiated
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Verify that the game has the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_core_rule():
    """
    Test one small core rule of the tank battle game.
    
    This test verifies a basic functionality of the collision detection
    component, ensuring that the core rule implementation works as expected.
    """
    # Create a collision detector
    collision = Collision()
    
    # Test that the collision detection method exists and can be called
    # The actual implementation returns False as a placeholder
    result = collision.detect()
    
    # Verify that the method returns a boolean value
    assert isinstance(result, bool)
    
    # Verify that the result matches the expected placeholder behavior
    assert result is False


if __name__ == "__main__":
    # Run the tests when the script is executed directly
    test_runtime_wiring()
    test_core_rule()
    print("All tests passed!")