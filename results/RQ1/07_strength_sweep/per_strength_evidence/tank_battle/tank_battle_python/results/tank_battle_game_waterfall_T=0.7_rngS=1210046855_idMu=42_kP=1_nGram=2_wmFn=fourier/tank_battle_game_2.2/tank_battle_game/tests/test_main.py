"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the main game components can be imported and initialized properly,
and that the core game logic executes without errors.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify all required components are initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    
    # Verify default values
    assert tank.x == 0.0
    assert tank.y == 0.0
    assert tank.direction == 0.0
    assert tank.speed == 5.0
    assert tank.fire_cooldown == 0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    
    # Verify default values
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    assert projectile.direction == 0.0
    assert projectile.speed == 10.0
    assert projectile.active is True


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    collision = Collision()
    
    # Verify default values
    assert collision.collision_distance == 10.0


def test_state_initialization():
    """Test that the State class can be initialized properly."""
    state = State()
    
    # Verify default values
    assert state.score == 0
    assert state.health == 100
    assert state.level == 1
    assert state.game_over is False
    assert state.winner is None


def test_game_run_execution():
    """Test that the game run method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the return value
    assert result == "Game cycle executed successfully"


def test_tank_movement():
    """Test that tank movement logic executes without error."""
    tank = Tank(x=10.0, y=20.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Execute movement
    tank.move()
    
    # Verify position changed
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_projectile_movement():
    """Test that projectile movement logic executes without error."""
    projectile = Projectile(x=10.0, y=20.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Execute movement
    projectile.move()
    
    # Verify position changed
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_collision_detection():
    """Test that collision detection logic works with simple case."""
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=5.0, y=5.0)  # Within collision distance
    
    collision = Collision()
    
    # Check collision - should be true since distance is sqrt(50) = 7.07 < 10
    result = collision.detect(tank, projectile)
    
    assert result is True


def test_state_update():
    """Test that state update returns expected data structure."""
    state = State()
    
    # Execute update
    result = state.update()
    
    # Verify return type and content
    assert isinstance(result, dict)
    assert "score" in result
    assert "health" in result
    assert "level" in result
    assert "game_over" in result
    assert "winner" in result
    
    # Verify default values
    assert result["score"] == 0
    assert result["health"] == 100
    assert result["level"] == 1
    assert result["game_over"] is False
    assert result["winner"] is None


def test_tank_firing_logic():
    """Test that tank firing logic works correctly."""
    tank = Tank()
    
    # Initially should be able to fire
    assert tank.should_fire() is True
    assert tank.fire_cooldown == 10
    
    # Fire and verify cooldown reset
    projectile = tank.fire()
    assert projectile is not None
    assert tank.fire_cooldown == 10
    
    # Should not be able to fire until cooldown expires
    for i in range(9):
        assert tank.should_fire() is False
        tank.fire_cooldown -= 1
    
    # Now should be able to fire again
    assert tank.should_fire() is True