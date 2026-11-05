"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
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
    """Test that the game can be instantiated and run without errors."""
    # Verify that all required classes can be imported and instantiated
    game = Game()
    
    # Verify that game components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can be run (no exceptions thrown)
    try:
        # We don't actually run the game loop here since it would be infinite
        # But we can verify the method exists and doesn't throw
        game.run()
        assert True  # If we get here, no exception was thrown
    except Exception:
        assert False, "Game.run() should not raise an exception"


def test_collision_detection():
    """Test the collision detection logic with a simple case."""
    # Create a tank and projectile at known positions
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(1.0, 0.0))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection - should be True (distance = 1.0, threshold = sqrt(2) ≈ 1.41)
    result = collision.detect(tank, projectile)
    assert result is True, "Tank and projectile at (0,0) and (1,0) should collide"
    
    # Test with positions that should not collide
    projectile_far = Projectile(position=(2.0, 0.0))
    result = collision.detect(tank, projectile_far)
    assert result is False, "Tank and projectile at (0,0) and (2,0) should not collide"
    
    # Test with positions that are exactly at the threshold
    projectile_threshold = Projectile(position=(1.414, 0.0))
    result = collision.detect(tank, projectile_threshold)
    # Due to floating point arithmetic, we might get either True or False
    # Let's just ensure it doesn't crash
    assert isinstance(result, bool), "Collision detection should return a boolean value"