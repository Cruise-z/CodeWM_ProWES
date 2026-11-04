"""
Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and validates one small core rule
as required by the protocol specification.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the game initializes correctly with all components."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert isinstance(game.get_tank(), Tank)
    assert isinstance(game.get_projectile(), Projectile)
    assert isinstance(game.get_collision(), Collision)
    assert isinstance(game.get_state(), State)


def test_game_run_executes_core_logic():
    """Test that the game run method executes core logic without errors."""
    # Arrange
    game = Game()
    
    # Act & Assert
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_tank_movement_and_firing():
    """Test that tank can move and fire projectiles."""
    # Arrange
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Act
    tank.move(distance=5.0)
    fire_result = tank.fire()
    
    # Assert
    assert fire_result is not None
    assert isinstance(fire_result, tuple)
    assert len(fire_result) == 2
    assert fire_result[0] == 10.0
    assert fire_result[1] == 10.0


def test_projectile_movement():
    """Test that projectile can move with time delta."""
    # Arrange
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Act
    original_pos = projectile.get_position()
    projectile.move(dt=1.0)
    new_pos = projectile.get_position()
    
    # Assert
    assert new_pos != original_pos
    assert new_pos[0] == 1.0
    assert new_pos[1] == 1.0


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Arrange
    collision = Collision()
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    # Act
    result = collision.detect(projectile, tank)
    
    # Assert
    assert isinstance(result, bool)


def test_state_update_with_collisions():
    """Test that state can be updated with projectiles and tanks."""
    # Arrange
    state = State()
    collision = Collision()
    projectile = Projectile(position=(0.0, 0.0))
    tank = Tank(position=(0.5, 0.5))
    
    # Act
    state.update(
        dt=1.0,
        projectiles=[projectile],
        tanks=[tank],
        collision_detector=collision,
        game_bounds=(-10.0, 10.0, -10.0, 10.0)
    )
    
    # Assert
    assert state.get_game_time() >= 0.0
    assert isinstance(state.get_score(), int)
    assert isinstance(state.is_game_over(), bool)
    assert state.get_winner() is None or isinstance(state.get_winner(), str)