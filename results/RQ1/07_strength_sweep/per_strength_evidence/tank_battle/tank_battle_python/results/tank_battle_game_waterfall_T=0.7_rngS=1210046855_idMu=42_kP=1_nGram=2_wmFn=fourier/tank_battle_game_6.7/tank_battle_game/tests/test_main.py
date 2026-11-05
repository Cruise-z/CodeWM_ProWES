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
    
    This test focuses on the tank firing logic by checking
    if a tank can fire a projectile based on cooldown timing.
    """
    # Create a tank
    tank = Tank(x=10, y=10, health=100)
    
    # Check that tank can fire initially (cooldown reset)
    current_time = 0.0
    assert tank.can_fire(current_time) is True
    
    # Fire the tank
    projectile = tank.fire(current_time)
    assert isinstance(projectile, Projectile)
    assert projectile.x == 10.0
    assert projectile.y == 10.0
    
    # Check that tank cannot fire immediately after firing (cooldown)
    current_time = 0.1
    assert tank.can_fire(current_time) is False
    
    # Fire again after cooldown period
    current_time = 0.7  # More than 0.5 seconds later
    assert tank.can_fire(current_time) is True
    new_projectile = tank.fire(current_time)
    assert isinstance(new_projectile, Projectile)
    assert new_projectile.x == 10.0
    assert new_projectile.y == 10.0


def test_core_rule_state_management():
    """
    Test one small core rule: game state updates.
    
    This test focuses on the state management by checking
    if the score is properly updated when a projectile hits something.
    """
    # Create a game state
    state = State(score=0, game_over=False)
    
    # Initialize state
    state.initialize()
    assert state.get_score() == 0
    
    # Create a dummy projectile
    projectile = object()  # We're just testing the update method signature
    
    # Update state with a projectile
    state.update(projectile)
    assert state.get_score() == 10
    
    # Update again
    state.update(projectile)
    assert state.get_score() == 20
    
    # Check game over status
    assert state.is_game_over() is False
    state.set_game_over(True)
    assert state.is_game_over() is True