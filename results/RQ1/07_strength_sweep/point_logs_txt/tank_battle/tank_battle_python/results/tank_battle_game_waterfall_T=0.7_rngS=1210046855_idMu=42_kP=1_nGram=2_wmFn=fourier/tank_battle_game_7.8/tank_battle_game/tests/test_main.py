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


def test_runtime_wiring() -> None:
    """
    Test that the main components can be instantiated and wired together properly.
    
    This test verifies the basic runtime setup by creating instances of all
    major game components and ensuring they can be initialized without errors.
    """
    # Test that we can create a Game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None or isinstance(game.projectile, Projectile)


def test_core_rule_collision_detection() -> None:
    """
    Test one small core rule: projectile collision detection.
    
    This test focuses on the collision detection logic by creating
    a projectile and verifying that it gets detected as colliding
    when it moves outside the defined boundaries.
    """
    # Create a collision detector
    collision = Collision()
    
    # Create a projectile that will definitely collide (out of bounds)
    projectile = Projectile(x=-1.0, y=50.0)  # X position is negative, should trigger collision
    
    # Check if collision is detected
    assert collision.detect(projectile) is True
    
    # Create another projectile that stays within bounds
    safe_projectile = Projectile(x=50.0, y=50.0)
    
    # Check that it doesn't collide
    assert collision.detect(safe_projectile) is False


def test_core_rule_tank_firing() -> None:
    """
    Test one small core rule: tank firing mechanics.
    
    This test ensures that tanks can fire projectiles according to their
    cooldown timing.
    """
    # Create a tank
    tank = Tank()
    
    # First fire should work immediately
    projectile = tank.fire(0.0)
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Second fire within cooldown should not work
    second_projectile = tank.fire(0.1)  # Way before cooldown period
    assert second_projectile is None


def test_core_rule_state_management() -> None:
    """
    Test one small core rule: game state updates.
    
    This test ensures that game state can be updated properly when
    projectiles are involved.
    """
    # Create a game state
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Check initial score
    assert state.get_score() == 0
    
    # Update state with a projectile
    state.update(None)  # No projectile provided
    assert state.get_score() == 0
    
    # Update state with a dummy projectile object
    class DummyProjectile:
        pass
    
    state.update(DummyProjectile())
    assert state.get_score() == 10
    
    # Check that game is not over initially
    assert state.is_game_over() is False
    
    # Set game over
    state.set_game_over(True)
    assert state.is_game_over() is True