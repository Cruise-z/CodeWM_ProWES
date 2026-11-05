"""
Protocol test for the tank battle game.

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
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_creation():
    """Test that Tank objects can be created with default and custom parameters."""
    # Test default initialization
    tank = Tank()
    assert tank is not None
    assert tank.get_position() == (0.0, 0.0)
    assert tank.get_health() == 100
    
    # Test custom initialization
    custom_tank = Tank(initial_position=(10.0, 20.0), max_health=150)
    assert custom_tank.get_position() == (10.0, 20.0)
    assert custom_tank.get_health() == 150


def test_tank_movement():
    """Test that Tank objects can move correctly."""
    tank = Tank(initial_position=(5.0, 5.0))
    initial_pos = tank.get_position()
    
    # Move the tank
    tank.move((2.0, 3.0))
    new_pos = tank.get_position()
    
    assert new_pos == (7.0, 8.0)
    assert initial_pos != new_pos


def test_tank_firing():
    """Test that Tank objects can fire projectiles correctly."""
    tank = Tank(initial_position=(10.0, 10.0))
    
    # Fire a projectile
    projectile_pos = tank.fire()
    assert projectile_pos == (10.0, 10.0)
    
    # Destroy the tank and try to fire again
    tank.take_damage(100)
    assert tank.is_destroyed() == True
    
    # Should not be able to fire when destroyed
    destroyed_projectile_pos = tank.fire()
    assert destroyed_projectile_pos is None


def test_projectile_movement():
    """Test that Projectile objects can move correctly."""
    projectile = Projectile(
        initial_position=(0.0, 0.0),
        initial_velocity=(1.0, 1.0)
    )
    
    # Activate the projectile
    projectile.set_active(True)
    
    # Move the projectile
    initial_pos = projectile.get_position()
    projectile.move()
    new_pos = projectile.get_position()
    
    assert new_pos == (1.0, 1.0)
    assert initial_pos != new_pos


def test_projectile_interaction():
    """Test that Projectile objects can interact with Tanks correctly."""
    # Create a tank and projectile
    tank = Tank(initial_position=(0.0, 0.0))
    projectile = Projectile(
        initial_position=(5.0, 0.0),  # Close enough to collide
        initial_velocity=(0.0, 0.0)
    )
    
    # Activate the projectile
    projectile.set_active(True)
    
    # Interact - should cause damage and destroy projectile
    result = projectile.interact(tank)
    
    assert result is True  # Interaction was successful
    assert tank.get_health() == 75  # 100 - 25 = 75
    assert projectile.get_active() is False  # Projectile destroyed


def test_collision_detection():
    """Test that Collision objects can detect collisions properly."""
    tank = Tank(initial_position=(0.0, 0.0))
    projectile = Projectile(
        initial_position=(9.0, 0.0),  # Within collision range
        initial_velocity=(0.0, 0.0)
    )
    
    collision = Collision()
    
    # Test collision detection
    collision_result = collision.detect_tank_projectile_collision(tank, projectile)
    
    assert collision_result is True


def test_game_state_management():
    """Test that State objects can manage game state correctly."""
    tank = Tank(initial_position=(0.0, 0.0))
    projectile = Projectile(
        initial_position=(9.0, 0.0),
        initial_velocity=(0.0, 0.0)
    )
    collision = Collision()
    state = State()
    
    # Activate the projectile
    projectile.set_active(True)
    
    # Update state - should detect collision and end game
    state.update(tank, projectile, collision)
    
    assert state.is_game_over() is True
    assert state.get_winner() == "Projectile"  # Tank was hit first, so projectile wins


def test_game_run_method():
    """Test that the Game.run method executes without error."""
    game = Game()
    
    # This should not raise an exception
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")