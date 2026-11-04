"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the main game components can be instantiated and wired together.
    
    This test verifies the basic runtime setup by creating all the required
    game components and ensuring they can be initialized without errors.
    """
    # Create all game components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that components were created successfully
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    
def test_core_collision_rule():
    """
    Test a small core rule: collision detection between tank and projectile.
    
    This test validates the collision detection logic by creating
    a tank and projectile at known positions and checking if collision
    is properly detected based on distance.
    """
    # Create a tank at position (0, 0)
    tank = Tank(x=0.0, y=0.0)
    
    # Create a projectile at position (3, 4) - distance = 5 units
    projectile = Projectile(x=3.0, y=4.0)
    
    # Create collision detector
    collision = Collision()
    
    # Check if collision is detected (should be true since distance = 5 = collision_distance)
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Move projectile further away (distance > 5)
    projectile.x = 6.0
    projectile.y = 0.0
    
    # Check collision again (should be false)
    result = collision.detect(tank, projectile)
    assert result is False
    
    # Move projectile closer again (distance = 3 < collision_distance)
    projectile.x = 3.0
    projectile.y = 0.0
    
    # Check collision again (should be true)
    result = collision.detect(tank, projectile)
    assert result is True