"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all components are properly initialized
    assert game.get_tank() is not None
    assert game.get_projectile() is not None
    assert game.get_collision() is not None
    assert game.get_state() is not None


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, the method executed successfully
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Test move method (should not raise exception)
    tank.move(distance=5.0)
    
    # Test fire method
    fire_position = tank.fire()
    assert fire_position is not None
    assert isinstance(fire_position, tuple)
    assert len(fire_position) == 2


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Test move method
    original_position = projectile.get_position()
    projectile.move(dt=1.0)
    new_position = projectile.get_position()
    
    # Position should have changed
    assert new_position != original_position
    assert new_position[0] > original_position[0]
    assert new_position[1] > original_position[1]


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Create a tank and projectile at known positions
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    # Test collision detection
    result = collision.detect(projectile, tank)
    assert isinstance(result, bool)


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Test that state initializes correctly
    assert state.get_tanks() == []
    assert state.get_projectiles() == []
    assert state.get_scores() == {}
    assert not state.is_game_over()
    assert state.get_winner() is None
    
    # Test reset functionality
    state.reset()
    assert state.get_tanks() == []
    assert state.get_projectiles() == []
    assert state.get_scores() == {}
    assert not state.is_game_over()
    assert state.get_winner() is None


def test_runtime_wiring():
    """Test that all modules can be imported and work together."""
    # Import all required modules
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances of all classes
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify they are all instances of their respective classes
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify basic method calls work
    tank.move()
    projectile.move(1.0)
    collision.detect(projectile, tank)
    state.update([tank], [projectile], collision)