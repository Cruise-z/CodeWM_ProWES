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
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(position=(0.0, 0.0))
    initial_position = tank._position
    
    # Move the tank
    tank.move(distance=5.0)
    
    # Check that position has changed
    assert tank._position != initial_position
    assert tank._position[0] == 5.0  # X position should be 5.0
    assert tank._position[1] == 0.0  # Y position should remain 0.0


def test_tank_firing():
    """Test basic tank firing functionality."""
    tank = Tank()
    
    # Fire the tank
    result = tank.fire()
    
    # Should return True indicating successful firing
    assert result is True


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(2.0, 1.0))
    initial_position = projectile._position
    
    # Move the projectile
    projectile.move(time_delta=1.0)
    
    # Check that position has changed
    assert projectile._position != initial_position
    assert projectile._position[0] == 2.0  # X position should be 2.0
    assert projectile._position[1] == 1.0  # Y position should be 1.0


def test_projectile_interaction():
    """Test basic projectile interaction functionality."""
    projectile = Projectile()
    
    # Interact with the projectile
    result = projectile.interact()
    
    # Should return True indicating successful interaction
    assert result is True


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test collision detection with overlapping rectangles
    result = collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=(0.3, 0.3),
        tank_size=(1.0, 1.0),
        projectile_size=(0.5, 0.5)
    )
    
    # Should detect collision
    assert result is True
    
    # Test collision detection with non-overlapping rectangles
    result = collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=(2.0, 2.0),
        tank_size=(1.0, 1.0),
        projectile_size=(0.5, 0.5)
    )
    
    # Should not detect collision
    assert result is False


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Initially score should be 0
    assert state.get_score() == 0
    assert state.is_game_over() is False
    assert state.get_winner() is None
    
    # Update state with collision
    state.update(collision_result=True)
    
    # Score should be incremented
    assert state.get_score() == 1
    assert state.is_game_over() is False
    assert state.get_winner() is None
    
    # Update state multiple times to trigger game over
    for _ in range(4):
        state.update(collision_result=True)
    
    # Game should be over now
    assert state.get_score() == 5
    assert state.is_game_over() is True
    assert state.get_winner() == "Player"


def test_runtime_wiring():
    """Test that all components can work together as expected."""
    # Create all game components
    tank = Tank(position=(1.0, 1.0))
    projectile = Projectile(position=(2.0, 2.0), velocity=(1.0, 1.0))
    collision = Collision()
    state = State()
    
    # Test movement
    tank.move(distance=2.0)
    assert tank._position[0] == 3.0
    
    # Test firing
    fire_result = tank.fire()
    assert fire_result is True
    
    # Test projectile movement
    projectile.move(time_delta=1.0)
    assert projectile._position[0] == 3.0
    assert projectile._position[1] == 3.0
    
    # Test collision detection
    collision_result = collision.detect(
        tank_position=tank._position,
        projectile_position=projectile._position,
        tank_size=(1.0, 1.0),
        projectile_size=(0.5, 0.5)
    )
    assert collision_result is True
    
    # Test state update
    state.update(collision_result=True)
    assert state.get_score() == 1