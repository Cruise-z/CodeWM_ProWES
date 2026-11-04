"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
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
    
    # Test moving forward
    initial_pos = tank._position
    tank.move(forward=True)
    assert tank._position != initial_pos
    
    # Test turning
    initial_direction = tank._direction
    tank.move(turn_left=True)
    assert tank._direction != initial_direction


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(position=(0.0, 0.0), direction=0.0)
    
    # Test movement
    initial_pos = projectile.get_position()
    projectile.move()
    assert projectile.get_position() != initial_pos


def test_collision_detection():
    """Test basic collision detection functionality."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(5.0, 0.0), direction=0.0)
    
    collision = Collision()
    
    # Test collision detection when projectiles are close
    result = collision.detect(tank, [projectile])
    assert result is not None


def test_game_state_management():
    """Test basic game state management."""
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state['score'] == 0
    assert initial_state['round'] == 1
    assert initial_state['game_over'] is False
    
    # Test score increment
    state.increment_score(10)
    assert state.get_score() == 10
    
    # Test round advancement
    state.next_round()
    assert state.get_round() == 2
    
    # Test game over setting
    state.set_game_over(True)
    assert state.is_game_over() is True