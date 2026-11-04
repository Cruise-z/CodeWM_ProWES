"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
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
    assert game is not None
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(position=(10.0, 10.0), direction=0.0)
    
    # Test initial position
    assert tank.get_position() == (10.0, 10.0)
    
    # Test moving forward
    tank.move(forward=True)
    # After moving forward 5 units at 0 degrees, should be at (15.0, 10.0)
    # But due to floating point precision, we check within tolerance
    pos = tank.get_position()
    assert abs(pos[0] - 15.0) < 0.001
    assert abs(pos[1] - 10.0) < 0.001
    
    # Test turning
    tank.turn(90.0)
    assert tank.get_direction() == 90.0
    
    # Test moving after turning
    tank.move(forward=True)
    pos = tank.get_position()
    assert abs(pos[0] - 15.0) < 0.001
    assert abs(pos[1] - 15.0) < 0.001


def test_projectile_activation_deactivation():
    """Test projectile activation and deactivation."""
    projectile = Projectile()
    
    # Initially inactive
    assert not projectile.is_active()
    
    # Activate projectile
    projectile.activate((0.0, 0.0), 45.0)
    assert projectile.is_active()
    assert projectile.get_position() == (0.0, 0.0)
    assert projectile.get_direction() == 45.0
    
    # Deactivate projectile
    projectile.deactivate()
    assert not projectile.is_active()


def test_collision_detection():
    """Test basic collision detection functionality."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    projectile = Projectile()
    
    # Set up projectile to be close to tank
    projectile.activate((10.0, 0.0), 0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Test collision when projectile is close to tank
    result = collision.detect(tank, [projectile])
    assert result is not None
    assert result[0] == 0  # Tank index
    assert result[1] == 0  # Projectile index


def test_game_state_management():
    """Test basic game state management."""
    state = State()
    
    # Test initial state
    game_state = state.get_state()
    assert game_state["game_running"] is True
    assert game_state["scores"]["player"] == 0
    assert game_state["scores"]["enemy"] == 0
    assert game_state["round_number"] == 1
    assert game_state["game_over"] is False
    
    # Test updating state
    state.update()
    game_state = state.get_state()
    assert game_state["game_running"] is True
    
    # Test adding score
    state.add_score("player", 10)
    scores = state.get_scores()
    assert scores["player"] == 10
    
    # Test advancing rounds
    state.next_round()
    assert state.get_round() == 2
    
    # Test setting game over
    state.set_game_over(True)
    assert state.get_game_over() is True