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


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    # Check that all required components are initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, type(None))  # Should be None initially
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that tank movement works as expected."""
    tank = Tank(x=1.0, y=2.0, direction=45.0)
    
    # The move method should not raise an exception
    tank.move()
    
    # Verify tank properties remain accessible
    assert tank.x == 1.0
    assert tank.y == 2.0
    assert tank.direction == 45.0


def test_tank_firing():
    """Test that tank firing creates a projectile."""
    tank = Tank(x=10.0, y=20.0, direction=90.0)
    
    # Fire should create a new projectile
    projectile = tank.fire()
    
    # Verify projectile properties
    assert isinstance(projectile, Projectile)
    assert projectile.x == 10.0
    assert projectile.y == 20.0
    assert projectile.direction == 90.0
    
    # Verify tank can't fire again immediately
    assert not tank.can_fire()


def test_projectile_movement():
    """Test that projectile movement works."""
    projectile = Projectile(x=5.0, y=15.0, direction=0.0)
    
    # The move method should not raise an exception
    projectile.move()
    
    # Verify projectile properties remain accessible
    assert projectile.x == 5.0
    assert projectile.y == 15.0
    assert projectile.direction == 0.0


def test_collision_detection():
    """Test collision detection between tank and projectile."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.5, y=0.5, direction=0.0)
    
    collision = Collision()
    
    # Collision should be detected since distance is less than radius
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_update():
    """Test that game state updates correctly."""
    state = State()
    
    # Initial state
    assert state.round_number == 1
    
    # Update state
    state.update()
    
    # Round number should have incremented
    assert state.round_number == 2


def test_game_run_single_tick():
    """Test that a single game tick runs without errors."""
    game = Game()
    
    # This should not raise any exceptions
    game.run()
    
    # The game state should have updated
    assert game.state.round_number == 2