"""
Protocol test for the tank battle game.

This module contains the minimal protocol test that verifies
the basic runtime wiring and one small core rule.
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
    
    # Verify all components are correctly instantiated
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank(x=10.0, y=20.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(dx=5.0, dy=10.0)
    
    # Verify position changed correctly
    assert tank.x == initial_x + 5.0
    assert tank.y == initial_y + 10.0


def test_projectile_creation():
    """Test that the Projectile class can be created properly."""
    projectile = Projectile(x=15.0, y=25.0, velocity_x=2.0, velocity_y=1.0, damage=30)
    
    # Verify all properties are set correctly
    assert projectile.x == 15.0
    assert projectile.y == 25.0
    assert projectile.velocity_x == 2.0
    assert projectile.velocity_y == 1.0
    assert projectile.damage == 30
    assert projectile.is_active() is True


def test_collision_detection():
    """Test that the Collision class can detect collisions properly."""
    collision = Collision()
    
    # Test with an active projectile that hasn't hit boundaries
    projectile = Projectile(x=50.0, y=50.0)
    assert collision.detect(projectile) is False
    
    # Test with a projectile that has moved out of bounds
    projectile_out_of_bounds = Projectile(x=-1.0, y=50.0)
    assert collision.detect(projectile_out_of_bounds) is True


def test_game_state_management():
    """Test that the State class manages game state properly."""
    state = State(score=100, game_over=True)
    
    # Verify initial state
    assert state.get_score() == 100
    assert state.is_game_over() is True
    
    # Test initialization resets state
    state.initialize()
    assert state.get_score() == 0
    assert state.is_game_over() is False
    
    # Test updating state with a projectile
    state.update()
    assert state.get_score() == 10  # Default increment


def test_runtime_wiring():
    """Test that all modules can be imported and work together as expected."""
    # Import all modules to ensure they can be loaded
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Verify all classes can be instantiated without error
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify basic functionality
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)