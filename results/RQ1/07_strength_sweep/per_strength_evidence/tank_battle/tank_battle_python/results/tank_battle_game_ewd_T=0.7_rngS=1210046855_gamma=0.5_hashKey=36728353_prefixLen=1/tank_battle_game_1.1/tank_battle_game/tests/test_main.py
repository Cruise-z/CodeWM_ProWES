"""
Protocol-level test for the tank battle game.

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
    assert tank.position == (0.0, 0.0)
    assert tank.direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile.position == (0.0, 0.0)
    assert projectile.velocity == (0.0, 0.0)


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
    """Test that the Tank can move correctly."""
    tank = Tank(position=(0.0, 0.0))
    original_position = tank.position
    tank.move(5.0)
    expected_position = (5.0, 0.0)
    assert tank.position == expected_position


def test_projectile_movement():
    """Test that the Projectile can move correctly."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(2.0, 3.0))
    original_position = projectile.position
    projectile.move(1.0)
    expected_position = (2.0, 3.0)
    assert projectile.position == expected_position


def test_collision_detection():
    """Test that collision detection works correctly."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    collision = Collision()
    
    # Should detect collision since distance is less than threshold (1.0)
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_loop_components():
    """Test that all components can be accessed through the Game class."""
    game = Game()
    
    # Verify that all required components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_state_update():
    """Test that the State can update correctly."""
    state = State()
    original_state = state.get_state()
    
    # Update the state
    state.update()
    
    # Check that state was updated
    updated_state = state.get_state()
    assert updated_state['score'] == original_state['score'] + 10
    assert updated_state['health'] == original_state['health'] - 1
    assert updated_state['is_game_over'] == False


def test_state_reset():
    """Test that the State can be reset correctly."""
    state = State()
    
    # Modify the state
    state.set_state({'score': 100, 'health': 50})
    
    # Reset the state
    state.reset()
    
    # Check that state was reset to defaults
    reset_state = state.get_state()
    assert reset_state['score'] == 0
    assert reset_state['health'] == 100
    assert reset_state['level'] == 1
    assert reset_state['is_game_over'] is False