"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core collision detection rule functions as expected.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    
    # Verify all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """Test that Tank movement works correctly."""
    tank = Tank(x=10.0, y=20.0)
    
    # Verify initial position
    assert tank.x == 10.0
    assert tank.y == 20.0
    
    # Move the tank
    tank.move(dx=5.0, dy=3.0)
    
    # Verify new position
    assert tank.x == 15.0
    assert tank.y == 23.0


def test_tank_firing():
    """Test that Tank firing works correctly."""
    tank = Tank()
    
    # First fire should succeed
    projectile = tank.fire(current_time=1.0)
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    
    # Second fire within cooldown should fail
    projectile2 = tank.fire(current_time=1.5)
    assert projectile2 is None


def test_projectile_movement():
    """Test that Projectile movement works correctly."""
    projectile = Projectile(x=0.0, y=0.0, speed=2.0)
    
    # Move the projectile
    projectile.move(dx=1.0, dy=1.0)
    
    # Verify new position
    assert projectile.x == 2.0  # speed * dx = 2.0 * 1.0
    assert projectile.y == 2.0  # speed * dy = 2.0 * 1.0


def test_projectile_interaction():
    """Test that Projectile interaction works correctly."""
    projectile = Projectile()
    
    # Initially projectile should be active
    assert projectile.is_active() is True
    
    # Move projectile far away
    projectile.move(dx=1000.0, dy=1000.0)
    projectile.interact()
    
    # Projectile should become inactive
    assert projectile.is_active() is False


def test_collision_detection():
    """Test that Collision detection works correctly."""
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=5.0, y=5.0)  # Within threshold distance
    collision = Collision(collision_threshold=10.0)
    
    # Collision should be detected
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Move projectile further away
    projectile.x = 15.0
    projectile.y = 15.0
    
    # Collision should not be detected
    result = collision.detect(tank, projectile)
    assert result is False


def test_game_state_management():
    """Test that State management works correctly."""
    state = State(initial_score=50, max_score=1000)
    
    # Verify initial state
    assert state.get_score() == 50
    assert state.is_game_over() is False
    
    # Update score
    state.update_score(points=10)
    assert state.get_score() == 60
    
    # Check game over condition
    state.update_score(points=940)  # 60 + 940 = 1000
    assert state.is_game_over() is True
    
    # Reset game state
    state.initialize()
    assert state.get_score() == 0
    assert state.is_game_over() is False


def test_runtime_wiring():
    """Test that all components can be wired together at runtime."""
    # This test ensures that all imports and basic instantiation works
    game = Game()
    
    # Verify all components are correctly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None
    
    # Verify that we can call methods on these objects
    # without raising exceptions
    try:
        game.tank.move(dx=1.0, dy=1.0)
        game.tank.can_fire(current_time=1.0)
        game.collision.detect(game.tank, None)
        game.state.initialize()
        game.state.update_score()
        success = True
    except Exception:
        success = False
    
    assert success is True