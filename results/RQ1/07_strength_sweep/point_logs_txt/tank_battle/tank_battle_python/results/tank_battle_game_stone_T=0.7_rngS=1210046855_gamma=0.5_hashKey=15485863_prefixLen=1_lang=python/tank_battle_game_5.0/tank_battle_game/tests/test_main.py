"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision, CollisionResult
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    initial_x = tank.x
    initial_y = tank.y
    
    tank.move(distance=1.0)
    
    # Check that tank moved
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank(x=5.0, y=5.0, direction=45.0)
    
    projectile = tank.fire()
    
    assert isinstance(projectile, Projectile)
    assert projectile.x == 5.0
    assert projectile.y == 5.0
    assert projectile.direction == 45.0


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    initial_x = projectile.x
    initial_y = projectile.y
    
    projectile.move()
    
    # Check that projectile moved
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.5, y=0.5, direction=0.0)
    
    collision = Collision()
    result = collision.detect(tank, projectile)
    
    assert isinstance(result, CollisionResult)
    assert "tank" in str(result)


def test_state_updates():
    """Test that the State class can update game state."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=1.0, y=1.0, direction=0.0)
    
    state = State()
    
    initial_round = state.round
    
    state.update(tank, projectile)
    
    # Check that round was incremented
    assert state.round == initial_round + 1


def test_game_run_integration():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    game.run()
    
    # The projectile should be created after running
    assert game.projectile is not None