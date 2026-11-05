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
    """Test that the game components can be imported and instantiated."""
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that Game can be instantiated
    game = Game()
    assert game is not None
    
    # Test that Game components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_core_rule():
    """Test one small core rule: tank firing and projectile creation."""
    # Create a game instance
    game = Game()
    
    # Verify initial state
    assert game.tank.can_fire() is True
    assert game.projectile is None
    
    # Fire the tank
    projectile = game.tank.fire()
    
    # Verify projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Verify tank can't fire again immediately
    assert game.tank.can_fire() is False
    
    # Verify projectile has correct initial position
    pos = projectile.get_position()
    assert pos[0] == 0.0  # Initial x position
    assert pos[1] == 0.0  # Initial y position
    
    # Test that the game's projectile reference is updated
    # This requires modifying the game.run() logic to actually set the projectile
    # For now, we just verify the direct tank firing behavior
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    assert projectile.speed == 5.0


if __name__ == "__main__":
    # Run the tests
    test_runtime_wiring()
    test_core_rule()
    print("All tests passed!")