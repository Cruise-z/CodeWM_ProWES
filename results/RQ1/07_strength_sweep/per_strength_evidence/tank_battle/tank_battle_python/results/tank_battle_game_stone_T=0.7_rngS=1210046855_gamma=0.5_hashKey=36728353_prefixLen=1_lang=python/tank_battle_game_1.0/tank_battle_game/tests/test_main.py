"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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


def test_game_components_exist():
    """Test that all required components are properly initialized in the Game."""
    game = Game()
    
    # Check that all components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_tank_initialization_with_params():
    """Test that the Tank class can be initialized with custom values."""
    tank = Tank(position=(10.0, 20.0), direction=45.0)
    assert tank._position == (10.0, 20.0)
    assert tank._direction == 45.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)


def test_projectile_initialization_with_params():
    """Test that the Projectile class can be initialized with custom values."""
    projectile = Projectile(position=(5.0, 15.0), velocity=(2.0, 3.0))
    assert projectile._position == (5.0, 15.0)
    assert projectile._velocity == (2.0, 3.0)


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
    expected_state = {
        'score': 0,
        'health': 100,
        'level': 1,
        'is_game_over': False
    }
    assert state.get_state() == expected_state


def test_collision_detection_basic():
    """Test the basic collision detection functionality."""
    # Create a tank at origin
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at the same position
    projectile = Projectile(position=(0.0, 0.0))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when objects are far apart."""
    # Create a tank at origin
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile far away
    projectile = Projectile(position=(2.0, 2.0))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    assert result is False


def test_game_run_method_exists():
    """Test that the Game.run() method exists and can be called."""
    game = Game()
    # This should not raise an exception
    game.run()


def test_state_update_method_exists():
    """Test that the State.update() method exists and can be called."""
    state = State()
    # This should not raise an exception
    state.update()


def test_projectile_move_method_exists():
    """Test that the Projectile.move() method exists and can be called."""
    projectile = Projectile()
    # This should not raise an exception
    projectile.move()


def test_tank_move_method_exists():
    """Test that the Tank.move() method exists and can be called."""
    tank = Tank()
    # This should not raise an exception
    tank.move()


def test_tank_fire_method_exists():
    """Test that the Tank.fire() method exists and can be called."""
    tank = Tank()
    # This should not raise an exception
    tank.fire()


def test_projectile_interact_method_exists():
    """Test that the Projectile.interact() method exists and can be called."""
    projectile = Projectile()
    # This should not raise an exception
    projectile.interact()