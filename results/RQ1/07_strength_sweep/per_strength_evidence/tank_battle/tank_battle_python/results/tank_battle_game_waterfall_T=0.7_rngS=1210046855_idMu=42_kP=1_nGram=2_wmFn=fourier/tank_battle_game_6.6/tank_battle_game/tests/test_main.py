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
    
    This test verifies the basic runtime setup by creating instances of
    all core game components and ensuring they can be imported and used.
    """
    # Test that we can create a Game instance
    game = Game()
    
    # Verify that all expected components are present and initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, type(None))  # Should be None initially
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Verify initial state
    assert game.state._score == 0
    assert game.state._game_over is False


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection with boundary.
    
    This test focuses on the collision detection logic by creating
    a projectile that moves out of bounds and verifying that
    the collision system detects it correctly.
    """
    # Create a collision detector
    collision = Collision()
    
    # Create a projectile that will go out of bounds
    projectile = Projectile(x=150, y=50, velocity_x=1.0, velocity_y=0.0)
    
    # Move the projectile to ensure it's out of bounds
    projectile.move()
    
    # Check if collision is detected (projectile should be out of bounds)
    result = collision.detect(projectile)
    assert result is True
    
    # Create a projectile within bounds
    safe_projectile = Projectile(x=50, y=50, velocity_x=1.0, velocity_y=0.0)
    
    # Move the projectile slightly
    safe_projectile.move()
    
    # Check if collision is not detected for a safe projectile
    result_safe = collision.detect(safe_projectile)
    assert result_safe is False


def test_core_rule_tank_firing():
    """
    Test one small core rule: tank firing mechanics.
    
    This test focuses on the tank firing logic by testing
    whether a tank can fire a projectile based on cooldown.
    """
    # Create a tank
    tank = Tank(x=10, y=10, health=100)
    
    # First fire should succeed (cooldown reset)
    current_time = 0.0
    projectile = tank.fire(current_time)
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile.x == 10.0
    assert projectile.y == 10.0
    
    # Second fire within cooldown should fail
    current_time = 0.1
    projectile2 = tank.fire(current_time)
    assert projectile2 is None
    
    # Fire after cooldown should succeed
    current_time = 0.7
    projectile3 = tank.fire(current_time)
    assert projectile3 is not None
    assert isinstance(projectile3, Projectile)