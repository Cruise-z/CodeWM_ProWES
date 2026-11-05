"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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
    
    # Verify all components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify position changed
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=1.0)
    
    # Verify position changed
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test collision detection with overlapping objects
    tank_pos = (0.0, 0.0)
    proj_pos = (0.1, 0.1)
    
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test collision detection with non-overlapping objects
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Verify initial state
    initial_score = state.score
    initial_lives = state.player_lives
    
    # Update state with collision
    state.update(collision_detected=True)
    
    # Verify score increased
    assert state.score == initial_score + 10
    
    # Update state with tank destruction
    state.update(tank_destroyed=True)
    
    # Verify lives decreased
    assert state.player_lives == initial_lives - 1


def test_runtime_wiring():
    """Test that all components work together in the game flow."""
    game = Game()
    
    # These calls should not raise exceptions
    # They represent the core orchestration flow
    game.tank.move()
    game.tank.fire()
    game.projectile.move()
    game.projectile.interact()
    game.collision.detect((0.0, 0.0), (0.1, 0.1))
    game.state.update()
    
    # All operations completed without exception
    assert True